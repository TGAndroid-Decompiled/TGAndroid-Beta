package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class s95 extends og8 {
    public final db5 T;

    public s95(db5 db5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = db5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        db5 db5Var = this.T;
        a95 a95Var = db5Var.l1;
        c95 c95Var = db5Var.s4;
        if (f > 0.0f) {
            float x = db5Var.b.getX() + c95Var.getX();
            float y = db5Var.b.getY() + c95Var.getY();
            RectF rectF = hm.P;
            rectF.set(x, y, a95Var.getMeasuredWidth() + x, a95Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            c95Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        a95 a95Var = this.T.l1;
        super.f();
        for (int i = 0; i < a95Var.getChildCount(); i++) {
            a95Var.getChildAt(i).invalidate();
        }
    }
}
