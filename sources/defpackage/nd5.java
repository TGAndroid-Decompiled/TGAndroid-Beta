package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class nd5 extends em8 {
    public final xe5 T;

    public nd5(xe5 xe5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = xe5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        xe5 xe5Var = this.T;
        vc5 vc5Var = xe5Var.h1;
        xc5 xc5Var = xe5Var.o4;
        if (f > 0.0f) {
            float x = xe5Var.b.getX() + xc5Var.getX();
            float y = xe5Var.b.getY() + xc5Var.getY();
            RectF rectF = bm.P;
            rectF.set(x, y, vc5Var.getMeasuredWidth() + x, vc5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            xc5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        vc5 vc5Var = this.T.h1;
        super.f();
        for (int i = 0; i < vc5Var.getChildCount(); i++) {
            vc5Var.getChildAt(i).invalidate();
        }
    }
}
