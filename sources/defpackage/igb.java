package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class igb extends ReplacementSpan {
    public final Paint a;
    public final y2c b;
    public final int c;

    public igb(int i, String str) {
        this.c = i;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(j6c.p1(0.1f, i));
        this.b = new y2c(str, 13.0f, cm.o());
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        RectF rectF = cm.P;
        int i6 = i3 + i5;
        rectF.set(f, (i6 - cm.M(20.0f)) / 2.0f, cm.M(12.0f) + f + this.b.c, (cm.M(20.0f) + i6) / 2.0f);
        canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), this.a);
        int i7 = this.c;
        this.b.c(f + cm.M(6.0f), i6 / 2.0f, 1.0f, i7, canvas);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (cm.M(12.0f) + this.b.c);
    }
}
