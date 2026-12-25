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
public final class mm1 extends FrameLayout {
    public final z6c a;
    public final bo b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public mm1(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        LinearLayout j = hd9.j(context, 1);
        addView(j, eff.d(-1, -2.0f, 119, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        f8c.X(textView, d7c.A6, z6cVar);
        j.addView(textView, eff.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        f8c.X(textView2, d7c.s6, z6cVar);
        j.addView(textView2, eff.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        bo boVar = new bo(context);
        this.b = boVar;
        boVar.setTypeface(cn.o());
        boVar.setTextSize(1, 13.0f);
        addView(boVar, eff.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            z6c z6cVar = this.a;
            if (z6cVar != null) {
                paint = z6cVar.c("paintDivider");
            } else {
                paint = d7c.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (uo6.a0) {
                    M = 0.0f;
                } else {
                    M = cn.M(17.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (uo6.a0) {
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
