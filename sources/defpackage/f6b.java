package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class f6b extends ReplacementSpan {
    public final Paint a;
    public final hsb b;
    public final int c;

    public f6b(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(svb.r1(0.1f, i));
        this.b = new hsb(str, 13.0f, ul.o());
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = ul.P;
        int i6 = i3 + i5;
        rectF.set(f, (i6 - ul.M(20.0f)) / 2.0f, ul.M(12.0f) + f + this.b.c, (ul.M(20.0f) + i6) / 2.0f);
        canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), this.a);
        int i7 = this.c;
        this.b.c(f + ul.M(6.0f), i6 / 2.0f, 1.0f, i7, canvas);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (ul.M(12.0f) + this.b.c);
    }
}
