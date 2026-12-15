package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public abstract class cg9 extends ag9 {
    public boolean g3;

    @Override
    public final void P0(Canvas canvas, RectF rectF, long j) {
        super.P0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof bg9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    rcb rcbVar = (rcb) ((bg9) childAt);
                    if (rcbVar.M) {
                        rcbVar.b(canvas, this);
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
            if (getChildAt(i) instanceof bg9) {
                bg9 bg9Var = (bg9) getChildAt(i);
                canvas.save();
                canvas.translate(bg9Var.getX(), bg9Var.getY());
                rcb rcbVar = (rcb) bg9Var;
                if (rcbVar.M) {
                    rcbVar.b(canvas, this);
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
