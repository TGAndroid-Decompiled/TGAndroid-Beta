package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class qp8 extends zr {
    public w0b e;
    public Paint f;
    public float h;

    @Override
    public final void draw(Canvas canvas) {
        int M = pl.M(10.0f);
        w0b w0bVar = this.e;
        w0bVar.c.set(pl.M(5.0f), pl.M(5.0f), getMeasuredWidth() - pl.M(5.0f), getMeasuredHeight() - pl.M(5.0f));
        float f = -M;
        w0bVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        w0bVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), this.f);
        super.draw(canvas);
    }
}
