package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class mj4 extends ReplacementSpan {
    public final ayb a;
    public final Paint b;
    public final int c;
    public final vub d;

    public mj4(String str, int i, ayb aybVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = aybVar;
        this.c = i;
        this.d = new vub(str, 9.33f, bm.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int u0 = eyb.u0(this.c, this.a);
        int p1 = eyb.p1(0.15f, u0);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        float f2 = (i5 + i3) / 2.0f;
        RectF rectF = bm.P;
        float M = bm.M(14.66f) / 2.0f;
        rectF.set(f, f2 - M, this.d.j() + f + bm.M(9.33f), M + f2);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint2);
        this.d.c(f + bm.M(4.66f), f2, 1.0f, u0, canvas);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + bm.M(9.33f));
    }
}
