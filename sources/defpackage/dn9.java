package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public abstract class dn9 extends bn9 {
    public boolean j3;

    @Override
    public final void P0(Canvas canvas, RectF rectF, long j) {
        super.P0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cn9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    pkb pkbVar = (pkb) ((cn9) childAt);
                    if (pkbVar.P) {
                        pkbVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        this.j3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof cn9) {
                cn9 cn9Var = (cn9) getChildAt(i);
                canvas.save();
                canvas.translate(cn9Var.getX(), cn9Var.getY());
                pkb pkbVar = (pkb) cn9Var;
                if (pkbVar.P) {
                    pkbVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (this.j3) {
            return;
        }
        super.invalidate();
        this.j3 = true;
    }
}
