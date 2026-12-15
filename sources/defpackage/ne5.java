package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ne5 extends an8 {
    public final xf5 T;

    public ne5(xf5 xf5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = xf5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        xf5 xf5Var = this.T;
        vd5 vd5Var = xf5Var.h1;
        xd5 xd5Var = xf5Var.o4;
        if (f > 0.0f) {
            float x = xf5Var.b.getX() + xd5Var.getX();
            float y = xf5Var.b.getY() + xd5Var.getY();
            RectF rectF = bm.P;
            rectF.set(x, y, vd5Var.getMeasuredWidth() + x, vd5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            xd5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        vd5 vd5Var = this.T.h1;
        super.f();
        for (int i = 0; i < vd5Var.getChildCount(); i++) {
            vd5Var.getChildAt(i).invalidate();
        }
    }
}
