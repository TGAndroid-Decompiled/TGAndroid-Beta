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
public final class jj1 extends FrameLayout {
    public final trb a;
    public final gm b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public jj1(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        LinearLayout i = jl9.i(context, 1);
        addView(i, rwe.d(-1, -2.0f, 119, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        vsb.X(textView, xrb.G6, trbVar);
        i.addView(textView, rwe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        vsb.X(textView2, xrb.y6, trbVar);
        i.addView(textView2, rwe.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        gm gmVar = new gm(context);
        this.b = gmVar;
        gmVar.setTypeface(hl.o());
        gmVar.setTextSize(1, 13.0f);
        addView(gmVar, rwe.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            trb trbVar = this.a;
            if (trbVar != null) {
                paint = trbVar.d("paintDivider");
            } else {
                paint = xrb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (xd6.a0) {
                    M = 0.0f;
                } else {
                    M = hl.M(17.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (xd6.a0) {
                    i = hl.M(17.0f);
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
