package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public abstract class af9 extends ye9 {
    public boolean g3;

    @Override
    public final void O0(Canvas canvas, RectF rectF, long j) {
        super.O0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ze9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    ebb ebbVar = (ebb) ((ze9) childAt);
                    if (ebbVar.M) {
                        ebbVar.b(canvas, this);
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
            if (getChildAt(i) instanceof ze9) {
                ze9 ze9Var = (ze9) getChildAt(i);
                canvas.save();
                canvas.translate(ze9Var.getX(), ze9Var.getY());
                ebb ebbVar = (ebb) ze9Var;
                if (ebbVar.M) {
                    ebbVar.b(canvas, this);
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
