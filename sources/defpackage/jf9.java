package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public abstract class jf9 extends hf9 {
    public boolean g3;

    @Override
    public final void O0(Canvas canvas, RectF rectF, long j) {
        super.O0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof if9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    ibb ibbVar = (ibb) ((if9) childAt);
                    if (ibbVar.M) {
                        ibbVar.b(canvas, this);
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
            if (getChildAt(i) instanceof if9) {
                if9 if9Var = (if9) getChildAt(i);
                canvas.save();
                canvas.translate(if9Var.getX(), if9Var.getY());
                ibb ibbVar = (ibb) if9Var;
                if (ibbVar.M) {
                    ibbVar.b(canvas, this);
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
