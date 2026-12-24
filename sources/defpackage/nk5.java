package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class nk5 extends cv8 {
    public final yl5 T;

    public nk5(yl5 yl5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = yl5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        yl5 yl5Var = this.T;
        vj5 vj5Var = yl5Var.k1;
        xj5 xj5Var = yl5Var.r4;
        if (f > 0.0f) {
            float x = yl5Var.b.getX() + xj5Var.getX();
            float y = yl5Var.b.getY() + xj5Var.getY();
            RectF rectF = cn.P;
            rectF.set(x, y, vj5Var.getMeasuredWidth() + x, vj5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            xj5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        vj5 vj5Var = this.T.k1;
        super.f();
        for (int i = 0; i < vj5Var.getChildCount(); i++) {
            vj5Var.getChildAt(i).invalidate();
        }
    }
}
