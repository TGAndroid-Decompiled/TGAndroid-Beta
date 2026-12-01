package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.view.View;
public final class toc extends ReplacementSpan {
    public final byte a;
    public final Object b;
    public final Object c;

    public toc(View[] viewArr) {
        this.a = (byte) 0;
        this.b = new q53(0.33d, 0.0d, 0.67d, 1.0d);
        this.c = viewArr;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float interpolation;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                q53 q53Var = (q53) obj;
                canvas.save();
                canvas.translate(f + gl.M(4.0f), i4 / 2.0f);
                long uptimeMillis = (SystemClock.uptimeMillis() % 250) + 500;
                for (int i6 = 0; i6 < 3; i6++) {
                    float min = Math.min(1.0f, ((float) (((i6 * 250) + uptimeMillis) % 750)) / 667.0f);
                    if (min <= 0.425f) {
                        interpolation = q53Var.getInterpolation(min / 0.425f);
                    } else {
                        interpolation = 1.0f - q53Var.getInterpolation((min - 0.425f) / 0.575f);
                    }
                    canvas.drawCircle(gl.O((q53Var.getInterpolation(min) * 16.0f) + 1.667f), gl.M(3.0f), gl.O(interpolation * 2.0f), paint);
                }
                canvas.restore();
                for (View view : (View[]) obj2) {
                    view.invalidate();
                }
                return;
            default:
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float e = nf4.e(fontMetrics.ascent, fontMetrics.descent, 2.0f, i4);
                float M = f + gl.M(8.0f);
                Paint paint2 = (Paint) obj2;
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(gl.M(1.1f));
                paint2.setColor(paint.getColor());
                canvas.drawCircle(M, e, gl.M(7.5f), paint2);
                TextPaint textPaint = (TextPaint) obj;
                textPaint.setColor(paint.getColor());
                textPaint.setTextSize(gl.M(10.5f));
                textPaint.setTextAlign(Paint.Align.CENTER);
                Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
                canvas.drawText(charSequence, i, i2, M, et2.B(fontMetrics2.ascent, fontMetrics2.descent, 2.0f, e), textPaint);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return gl.M(20.0f);
            default:
                return gl.M(18.0f);
        }
    }

    public toc() {
        this.a = (byte) 1;
        this.b = new TextPaint(1);
        this.c = new Paint(1);
    }
}
