package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
public final class bq6 extends ReplacementSpan {
    public final String a;
    public final boolean b;
    public final TextPaint c;
    public final Paint d;
    public final float e;
    public final dq6 f;

    public bq6(dq6 dq6Var, int i, boolean z) {
        this.f = dq6Var;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.d = new Paint(1);
        String valueOf = String.valueOf(i);
        this.a = valueOf;
        this.b = z;
        textPaint.setTextSize(nm.O(11.0f));
        textPaint.setTypeface(nm.o());
        this.e = Math.max(nm.M(7.333f), textPaint.measureText(valueOf)) + nm.M(10.0f);
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int i6;
        float M = f + nm.M(5.0f);
        float M2 = ((i3 + i5) / 2.0f) + nm.M(1.0f);
        float M3 = nm.M(17.333f) / 2.0f;
        if (this.b) {
            i6 = aje.xi;
        } else {
            i6 = aje.O9;
        }
        dq6 dq6Var = this.f;
        int themedColor = dq6Var.getThemedColor(i6);
        Paint paint2 = this.d;
        paint2.setColor(themedColor);
        int themedColor2 = dq6Var.getThemedColor(aje.m8);
        TextPaint textPaint = this.c;
        textPaint.setColor(themedColor2);
        RectF rectF = nm.P;
        float f2 = this.e;
        rectF.set(M, M2 - M3, M + f2, M2 + M3);
        canvas.drawRoundRect(rectF, M3, M3, paint2);
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        float B = du2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, M2);
        String str = this.a;
        canvas.drawText(str, ((f2 - textPaint.measureText(str)) / 2.0f) + M, B, textPaint);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) Math.ceil(nm.M(5.0f) + this.e);
    }
}
