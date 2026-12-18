package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class gj5 extends qt8 {
    public final rk5 T;

    public gj5(rk5 rk5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = rk5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        rk5 rk5Var = this.T;
        oi5 oi5Var = rk5Var.k1;
        qi5 qi5Var = rk5Var.r4;
        if (f > 0.0f) {
            float x = rk5Var.b.getX() + qi5Var.getX();
            float y = rk5Var.b.getY() + qi5Var.getY();
            RectF rectF = cm.P;
            rectF.set(x, y, oi5Var.getMeasuredWidth() + x, oi5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            qi5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        oi5 oi5Var = this.T.k1;
        super.f();
        for (int i = 0; i < oi5Var.getChildCount(); i++) {
            oi5Var.getChildAt(i).invalidate();
        }
    }
}
