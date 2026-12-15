package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class le5 extends ym8 {
    public final vf5 T;

    public le5(vf5 vf5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = vf5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        vf5 vf5Var = this.T;
        td5 td5Var = vf5Var.h1;
        vd5 vd5Var = vf5Var.o4;
        if (f > 0.0f) {
            float x = vf5Var.b.getX() + vd5Var.getX();
            float y = vf5Var.b.getY() + vd5Var.getY();
            RectF rectF = bm.P;
            rectF.set(x, y, td5Var.getMeasuredWidth() + x, td5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            vd5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        td5 td5Var = this.T.h1;
        super.f();
        for (int i = 0; i < td5Var.getChildCount(); i++) {
            td5Var.getChildAt(i).invalidate();
        }
    }
}
