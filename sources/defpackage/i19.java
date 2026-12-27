package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class i19 extends mt {
    public meb e;
    public Paint f;
    public float h;

    @Override
    public final void draw(Canvas canvas) {
        int M = an.M(10.0f);
        meb mebVar = this.e;
        mebVar.c.set(an.M(5.0f), an.M(5.0f), getMeasuredWidth() - an.M(5.0f), getMeasuredHeight() - an.M(5.0f));
        float f = -M;
        mebVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        mebVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), this.f);
        super.draw(canvas);
    }
}
