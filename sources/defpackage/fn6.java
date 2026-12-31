package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
public final class fn6 extends ReplacementSpan {
    public final String a;
    public final boolean b;
    public final TextPaint c;
    public final Paint d;
    public final float e;
    public final hn6 f;

    public fn6(hn6 hn6Var, int i, boolean z) {
        this.f = hn6Var;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.d = new Paint(1);
        String valueOf = String.valueOf(i);
        this.a = valueOf;
        this.b = z;
        textPaint.setTextSize(pm.O(11.0f));
        textPaint.setTypeface(pm.o());
        this.e = Math.max(pm.M(7.333f), textPaint.measureText(valueOf)) + pm.M(10.0f);
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        float M = f + pm.M(5.0f);
        float M2 = ((i3 + i5) / 2.0f) + pm.M(1.0f);
        float M3 = pm.M(17.333f) / 2.0f;
        if (this.b) {
            i6 = ave.xi;
        } else {
            i6 = ave.O9;
        }
        hn6 hn6Var = this.f;
        int themedColor = hn6Var.getThemedColor(i6);
        Paint paint2 = this.d;
        paint2.setColor(themedColor);
        int themedColor2 = hn6Var.getThemedColor(ave.m8);
        TextPaint textPaint = this.c;
        textPaint.setColor(themedColor2);
        RectF rectF = pm.P;
        float f2 = this.e;
        rectF.set(M, M2 - M3, M + f2, M2 + M3);
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float B = os2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, M2);
        String str = this.a;
        canvas.drawText(str, ((f2 - textPaint.measureText(str)) / 2.0f) + M, B, textPaint);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) Math.ceil(pm.M(5.0f) + this.e);
    }
}
