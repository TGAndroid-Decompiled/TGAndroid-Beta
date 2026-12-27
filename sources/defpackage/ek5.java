package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ek5 extends yu8 {
    public final pl5 T;

    public ek5(pl5 pl5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = pl5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        pl5 pl5Var = this.T;
        mj5 mj5Var = pl5Var.k1;
        oj5 oj5Var = pl5Var.r4;
        if (f > 0.0f) {
            float x = pl5Var.b.getX() + oj5Var.getX();
            float y = pl5Var.b.getY() + oj5Var.getY();
            RectF rectF = an.P;
            rectF.set(x, y, mj5Var.getMeasuredWidth() + x, mj5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            oj5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        mj5 mj5Var = this.T.k1;
        super.f();
        for (int i = 0; i < mj5Var.getChildCount(); i++) {
            mj5Var.getChildAt(i).invalidate();
        }
    }
}
