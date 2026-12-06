package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public abstract class ee9 extends ce9 {
    public boolean g3;

    @Override
    public final void O0(Canvas canvas, RectF rectF, long j) {
        super.O0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof de9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    nab nabVar = (nab) ((de9) childAt);
                    if (nabVar.M) {
                        nabVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        this.g3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof de9) {
                de9 de9Var = (de9) getChildAt(i);
                canvas.save();
                canvas.translate(de9Var.getX(), de9Var.getY());
                nab nabVar = (nab) de9Var;
                if (nabVar.M) {
                    nabVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (this.g3) {
            return;
        }
        super.invalidate();
        this.g3 = true;
    }
}
