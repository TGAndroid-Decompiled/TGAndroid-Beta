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
public final class ql1 extends FrameLayout {
    public final f6c a;
    public final bn b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public ql1(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        LinearLayout k = le9.k(context, 1);
        addView(k, zdf.d(-1, -2.0f, 119, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        m7c.X(textView, j6c.A6, f6cVar);
        k.addView(textView, zdf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        m7c.X(textView2, j6c.s6, f6cVar);
        k.addView(textView2, zdf.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        bn bnVar = new bn(context);
        this.b = bnVar;
        bnVar.setTypeface(cm.o());
        bnVar.setTextSize(1, 13.0f);
        addView(bnVar, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            f6c f6cVar = this.a;
            if (f6cVar != null) {
                paint = f6cVar.c("paintDivider");
            } else {
                paint = j6c.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (on6.a0) {
                    M = 0.0f;
                } else {
                    M = cm.M(17.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (on6.a0) {
                    i = cm.M(17.0f);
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
