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
public final class uk1 extends FrameLayout {
    public final iwb a;
    public final an b;
    public final TextView c;
    public final TextView d;
    public final DecimalFormat e;
    public boolean f;

    public uk1(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        LinearLayout j = op9.j(context, 1);
        addView(j, k1f.d(-1, -2.0f, 119, 17.0f, 9.0f, 130.0f, 9.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        lxb.X(textView, nwb.G6, iwbVar);
        j.addView(textView, k1f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        lxb.X(textView2, nwb.y6, iwbVar);
        j.addView(textView2, k1f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2));
        an anVar = new an(context);
        this.b = anVar;
        anVar.setTypeface(bm.o());
        anVar.setTextSize(1, 13.0f);
        addView(anVar, k1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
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
            iwb iwbVar = this.a;
            if (iwbVar != null) {
                paint = iwbVar.e("paintDivider");
            } else {
                paint = nwb.j0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (kh6.a0) {
                    M = 0.0f;
                } else {
                    M = bm.M(17.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (kh6.a0) {
                    i = bm.M(17.0f);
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
