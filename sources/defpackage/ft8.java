package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class ft8 extends ms {
    public z4b e;
    public Paint f;
    public float h;

    @Override
    public final void draw(Canvas canvas) {
        int M = bm.M(10.0f);
        z4b z4bVar = this.e;
        z4bVar.c.set(bm.M(5.0f), bm.M(5.0f), getMeasuredWidth() - bm.M(5.0f), getMeasuredHeight() - bm.M(5.0f));
        float f = -M;
        z4bVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        z4bVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), this.f);
        super.draw(canvas);
    }
}
