package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class gr8 extends es {
    public s2b e;
    public Paint f;
    public float h;

    @Override
    public final void draw(Canvas canvas) {
        int M = ul.M(10.0f);
        s2b s2bVar = this.e;
        s2bVar.c.set(ul.M(5.0f), ul.M(5.0f), getMeasuredWidth() - ul.M(5.0f), getMeasuredHeight() - ul.M(5.0f));
        float f = -M;
        s2bVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        s2bVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, ul.M(18.0f), ul.M(18.0f), this.f);
        super.draw(canvas);
    }
}
