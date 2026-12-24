package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
public final class om1 extends FrameLayout {
    public final h8c a;
    public final bo b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public om1(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        LinearLayout j = dg9.j(context, 1);
        addView(j, mgf.d(-1, -2.0f, 119, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        n9c.X(textView, l8c.A6, h8cVar);
        j.addView(textView, mgf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        n9c.X(textView2, l8c.s6, h8cVar);
        j.addView(textView2, mgf.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        bo boVar = new bo(context);
        this.b = boVar;
        boVar.setTypeface(cn.o());
        boVar.setTextSize(1, 13.0f);
        addView(boVar, mgf.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.e = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setMaximumFractionDigits(12);
        decimalFormat.setGroupingUsed(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float M;
        int i;
        super.onDraw(canvas);
        if (this.f) {
            h8c h8cVar = this.a;
            if (h8cVar != null) {
                paint = h8cVar.c("paintDivider");
            } else {
                paint = l8c.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (xo6.a0) {
                    M = 0.0f;
                } else {
                    M = cn.M(17.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (xo6.a0) {
                    i = cn.M(17.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
