package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class qi4 extends ReplacementSpan {
    public final hvb a;
    public final Paint b;
    public final int c;
    public final asb d;

    public qi4(String str, int i, hvb hvbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = hvbVar;
        this.c = i;
        this.d = new asb(str, 9.33f, pl.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int v0 = lvb.v0(this.c, this.a);
        int p1 = lvb.p1(0.15f, v0);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        float f2 = (i5 + i3) / 2.0f;
        RectF rectF = pl.P;
        float M = pl.M(14.66f) / 2.0f;
        rectF.set(f, f2 - M, this.d.j() + f + pl.M(9.33f), M + f2);
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint2);
        this.d.c(f + pl.M(4.66f), f2, 1.0f, v0, canvas);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + pl.M(9.33f));
    }
}
