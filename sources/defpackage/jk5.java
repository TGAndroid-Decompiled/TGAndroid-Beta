package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class jk5 extends cu8 {
    public final ul5 T;

    public jk5(ul5 ul5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = ul5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        ul5 ul5Var = this.T;
        rj5 rj5Var = ul5Var.k1;
        tj5 tj5Var = ul5Var.r4;
        if (f > 0.0f) {
            float x = ul5Var.b.getX() + tj5Var.getX();
            float y = ul5Var.b.getY() + tj5Var.getY();
            RectF rectF = cn.P;
            rectF.set(x, y, rj5Var.getMeasuredWidth() + x, rj5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            tj5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        rj5 rj5Var = this.T.k1;
        super.f();
        for (int i = 0; i < rj5Var.getChildCount(); i++) {
            rj5Var.getChildAt(i).invalidate();
        }
    }
}
