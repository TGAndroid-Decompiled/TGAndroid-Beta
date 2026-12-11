package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class bs8 extends ls {
    public j3b e;
    public Paint f;
    public float h;

    @Override
    public final void draw(Canvas canvas) {
        int M = am.M(10.0f);
        j3b j3bVar = this.e;
        j3bVar.c.set(am.M(5.0f), am.M(5.0f), getMeasuredWidth() - am.M(5.0f), getMeasuredHeight() - am.M(5.0f));
        float f = -M;
        j3bVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        j3bVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = am.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, am.M(18.0f), am.M(18.0f), this.f);
        super.draw(canvas);
    }
}
