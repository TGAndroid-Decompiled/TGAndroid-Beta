package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
public final class sob extends ReplacementSpan {
    public float a;
    public final String b;
    public final int c;
    public final Paint d;

    public sob(int i, Paint paint, String str) {
        this.b = str;
        this.c = i;
        this.d = paint;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2 = (i3 + i5) / 2.0f;
        paint.setColor(this.c);
        float M = gl.M(19.0f) / 2.0f;
        canvas.drawRoundRect(f, f2 - M, f + this.a + gl.M(11.33f), f2 + M, M, M, this.d);
        canvas.drawText(this.b, gl.O(5.66f) + f, i5 - gl.M(6.0f), paint);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float O = gl.O(11.33f);
        float measureText = paint.measureText(this.b);
        this.a = measureText;
        return (int) (O + measureText);
    }
}
