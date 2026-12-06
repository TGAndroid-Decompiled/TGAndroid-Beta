package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
public final class s05 extends ReplacementSpan {
    public final TextPaint a;
    public final Paint b;
    public final RectF c;
    public final boolean d;

    public s05(int i, boolean z) {
        TextPaint textPaint = new TextPaint(1);
        this.a = textPaint;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new RectF();
        this.d = z;
        textPaint.setTypeface(ul.p1("fonts/rmono.ttf"));
        textPaint.setTextSize(ul.M(13.0f));
        textPaint.setColor(i);
        paint.setColor(svb.r1(0.08f, i));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = this.a;
        float measureText = textPaint.measureText(charSequence, i, i2);
        float f2 = (i3 + i5) / 2.0f;
        RectF rectF = this.c;
        rectF.set(f, f2 - ul.M(9.5f), f + measureText + ul.M(8.0f), ul.M(9.5f) + f2);
        canvas.drawRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), this.b);
        if (this.d) {
            int color = textPaint.getColor();
            int r1 = svb.r1(0.0f, color);
            float M = f + ul.M(4.0f);
            textPaint.setShader(new LinearGradient(M, 0.0f, M + measureText, 0.0f, new int[]{color, r1, r1, color}, new float[]{0.17f, 0.41f, 0.59f, 0.87f}, Shader.TileMode.CLAMP));
        }
        Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
        canvas.drawText(charSequence, i, i2, f + ul.M(4.0f), gu2.A(fontMetrics.ascent, fontMetrics.descent, 2.0f, f2), textPaint);
        textPaint.setShader(null);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return ul.M(11.0f) + ((int) Math.ceil(this.a.measureText(charSequence, i, i2)));
    }
}
