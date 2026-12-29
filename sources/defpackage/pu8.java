package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class pu8 extends ys {
    public b5b e;
    public Paint f;
    public float h;

    @Override
    public final void draw(Canvas canvas) {
        int M = nm.M(10.0f);
        b5b b5bVar = this.e;
        b5bVar.c.set(nm.M(5.0f), nm.M(5.0f), getMeasuredWidth() - nm.M(5.0f), getMeasuredHeight() - nm.M(5.0f));
        float f = -M;
        b5bVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        b5bVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), this.f);
        super.draw(canvas);
    }
}
