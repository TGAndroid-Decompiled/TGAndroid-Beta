package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ke5 extends xm8 {
    public final uf5 T;

    public ke5(uf5 uf5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = uf5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        uf5 uf5Var = this.T;
        sd5 sd5Var = uf5Var.h1;
        ud5 ud5Var = uf5Var.o4;
        if (f > 0.0f) {
            float x = uf5Var.b.getX() + ud5Var.getX();
            float y = uf5Var.b.getY() + ud5Var.getY();
            RectF rectF = bm.P;
            rectF.set(x, y, sd5Var.getMeasuredWidth() + x, sd5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            ud5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        sd5 sd5Var = this.T.h1;
        super.f();
        for (int i = 0; i < sd5Var.getChildCount(); i++) {
            sd5Var.getChildAt(i).invalidate();
        }
    }
}
