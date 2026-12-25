package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class m09 extends ot {
    public tdb e;
    public Paint f;
    public float h;

    @Override
    public final void draw(Canvas canvas) {
        int M = cn.M(10.0f);
        tdb tdbVar = this.e;
        tdbVar.c.set(cn.M(5.0f), cn.M(5.0f), getMeasuredWidth() - cn.M(5.0f), getMeasuredHeight() - cn.M(5.0f));
        float f = -M;
        tdbVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        tdbVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), this.f);
        super.draw(canvas);
    }
}
