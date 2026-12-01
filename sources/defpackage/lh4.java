package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class lh4 extends ReplacementSpan {
    public final ysb a;
    public final Paint b;
    public final int c;
    public final spb d;

    public lh4(String str, int i, ysb ysbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = ysbVar;
        this.c = i;
        this.d = new spb(str, 9.33f, gl.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int v0 = ctb.v0(this.c, this.a);
        int p1 = ctb.p1(0.15f, v0);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        float f2 = (i5 + i3) / 2.0f;
        RectF rectF = gl.P;
        float M = gl.M(14.66f) / 2.0f;
        rectF.set(f, f2 - M, this.d.j() + f + gl.M(9.33f), M + f2);
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint2);
        this.d.c(f + gl.M(4.66f), f2, 1.0f, v0, canvas);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + gl.M(9.33f));
    }
}
