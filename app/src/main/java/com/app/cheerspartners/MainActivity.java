package com.app.cheerspartners;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextTotalExpense, editTextTravelers;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textTripExpenseSplitResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTotalExpense = findViewById(R.id.editTextTotalExpense);
        editTextTravelers = findViewById(R.id.editTextTravelers);
        btnCalculate = findViewById(R.id.btnCalculateTripExpenseSplit);
        btnCopy = findViewById(R.id.btnCopyTripExpenseSplit);
        btnShare = findViewById(R.id.btnShareTripExpenseSplit);
        btnReset = findViewById(R.id.btnResetTripExpenseSplit);
        resultCard = findViewById(R.id.resultCardTripExpenseSplit);
        textTripExpenseSplitResult = findViewById(R.id.textTripExpenseSplitResult);

        resultCard.setVisibility(View.VISIBLE);
        textTripExpenseSplitResult.setText("Cost per traveler will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateTripExpenseSplit();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateTripExpenseSplit() {
        String totalStr = editTextTotalExpense.getText().toString().trim();
        String travelersStr = editTextTravelers.getText().toString().trim();

        if (totalStr.isEmpty() || travelersStr.isEmpty()) {
            Toast.makeText(this, "Enter total expense and travelers.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double total = Double.parseDouble(totalStr);
            int travelers = Integer.parseInt(travelersStr);

            if (total <= 0 || travelers <= 0) {
                resultText = "Expense and travelers must be greater than zero.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double split = total / travelers;
                resultText = "Cost per Traveler: " + String.format("%.2f", split);
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }
            textTripExpenseSplitResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textTripExpenseSplitResult.setText("Cost per traveler will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("TripExpenseSplit Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextTotalExpense.setText("");
        editTextTravelers.setText("");
        resultText = "";
        textTripExpenseSplitResult.setText("Cost per traveler will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}