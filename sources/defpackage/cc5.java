package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class cc5 extends qk8 {
    public final nd5 T;

    public cc5(nd5 nd5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = nd5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        nd5 nd5Var = this.T;
        kb5 kb5Var = nd5Var.h1;
        mb5 mb5Var = nd5Var.o4;
        if (f > 0.0f) {
            float x = nd5Var.b.getX() + mb5Var.getX();
            float y = nd5Var.b.getY() + mb5Var.getY();
            RectF rectF = pl.P;
            rectF.set(x, y, kb5Var.getMeasuredWidth() + x, kb5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            mb5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        kb5 kb5Var = this.T.h1;
        super.f();
        for (int i = 0; i < kb5Var.getChildCount(); i++) {
            kb5Var.getChildAt(i).invalidate();
        }
    }
}
