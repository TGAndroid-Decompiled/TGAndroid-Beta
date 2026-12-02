package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class tb5 extends ij8 {
    public final ed5 T;

    public tb5(ed5 ed5Var, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = ed5Var;
    }

    @Override
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        ed5 ed5Var = this.T;
        bb5 bb5Var = ed5Var.h1;
        db5 db5Var = ed5Var.o4;
        if (f > 0.0f) {
            float x = ed5Var.b.getX() + db5Var.getX();
            float y = ed5Var.b.getY() + db5Var.getY();
            RectF rectF = ol.P;
            rectF.set(x, y, bb5Var.getMeasuredWidth() + x, bb5Var.getMeasuredHeight() + y);
            canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
            canvas.translate(x, y);
            db5Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void f() {
        bb5 bb5Var = this.T.h1;
        super.f();
        for (int i = 0; i < bb5Var.getChildCount(); i++) {
            bb5Var.getChildAt(i).invalidate();
        }
    }
}
