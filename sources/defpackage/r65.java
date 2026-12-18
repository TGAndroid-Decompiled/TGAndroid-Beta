package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
public final class r65 extends ReplacementSpan {
    public final TextPaint a;
    public final Paint b;
    public final RectF c;
    public final boolean d;

    public r65(int i, boolean z) {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new RectF();
        this.d = z;
        textPaint.setTypeface(cm.q1("fonts/rmono.ttf"));
        textPaint.setTextSize(cm.M(13.0f));
        textPaint.setColor(i);
        paint.setColor(j6c.p1(0.08f, i));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = this.a;
        float measureText = textPaint.measureText(charSequence, i, i2);
        float f2 = (i3 + i5) / 2.0f;
        RectF rectF = this.c;
        rectF.set(f, f2 - cm.M(9.5f), f + measureText + cm.M(8.0f), cm.M(9.5f) + f2);
        canvas.drawRoundRect(rectF, cm.M(6.0f), cm.M(6.0f), this.b);
        if (this.d) {
            int color = textPaint.getColor();
            int p1 = j6c.p1(0.0f, color);
            float M = f + cm.M(4.0f);
            textPaint.setShader(new LinearGradient(M, 0.0f, M + measureText, 0.0f, new int[]{color, p1, p1, color}, new float[]{0.17f, 0.41f, 0.59f, 0.87f}, Shader.TileMode.CLAMP));
        }
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(charSequence, i, i2, f + cm.M(4.0f), xv2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, f2), textPaint);
        textPaint.setShader(null);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return cm.M(11.0f) + ((int) Math.ceil(this.a.measureText(charSequence, i, i2)));
    }
}
