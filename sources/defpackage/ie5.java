package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ie5 extends um8 {
    public final sf5 T;

    public ie5(sf5 sf5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = sf5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        sf5 sf5Var = this.T;
        qd5 qd5Var = sf5Var.h1;
        sd5 sd5Var = sf5Var.o4;
        if (f > 0.0f) {
            float x = sf5Var.b.getX() + sd5Var.getX();
            float y = sf5Var.b.getY() + sd5Var.getY();
            RectF rectF = bm.P;
            rectF.set(x, y, qd5Var.getMeasuredWidth() + x, qd5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            sd5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        qd5 qd5Var = this.T.h1;
        super.f();
        for (int i = 0; i < qd5Var.getChildCount(); i++) {
            qd5Var.getChildAt(i).invalidate();
        }
    }
}
