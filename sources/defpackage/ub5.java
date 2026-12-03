package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ub5 extends ij8 {
    public final fd5 T;

    public ub5(fd5 fd5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = fd5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        fd5 fd5Var = this.T;
        cb5 cb5Var = fd5Var.h1;
        eb5 eb5Var = fd5Var.o4;
        if (f > 0.0f) {
            float x = fd5Var.b.getX() + eb5Var.getX();
            float y = fd5Var.b.getY() + eb5Var.getY();
            RectF rectF = pl.P;
            rectF.set(x, y, cb5Var.getMeasuredWidth() + x, cb5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            eb5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        cb5 cb5Var = this.T.h1;
        super.f();
        for (int i = 0; i < cb5Var.getChildCount(); i++) {
            cb5Var.getChildAt(i).invalidate();
        }
    }
}
