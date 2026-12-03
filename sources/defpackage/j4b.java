package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class j4b extends ReplacementSpan {
    public final Paint a;
    public final mqb b;
    public final int c;

    public j4b(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(wtb.p1(0.1f, i));
        this.b = new mqb(str, 13.0f, ol.o());
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = ol.P;
        int i6 = i3 + i5;
        rectF.set(f, (i6 - ol.M(20.0f)) / 2.0f, ol.M(12.0f) + f + this.b.c, (ol.M(20.0f) + i6) / 2.0f);
        canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), this.a);
        int i7 = this.c;
        this.b.c(f + ol.M(6.0f), i6 / 2.0f, 1.0f, i7, canvas);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (ol.M(12.0f) + this.b.c);
    }
}
