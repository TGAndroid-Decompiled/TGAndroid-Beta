package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public abstract class gg9 extends eg9 {
    public boolean g3;

    @Override
    public final void P0(Canvas canvas, RectF rectF, long j) {
        super.P0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof fg9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    vcb vcbVar = (vcb) ((fg9) childAt);
                    if (vcbVar.M) {
                        vcbVar.b(canvas, this);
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
            if (getChildAt(i) instanceof fg9) {
                fg9 fg9Var = (fg9) getChildAt(i);
                canvas.save();
                canvas.translate(fg9Var.getX(), fg9Var.getY());
                vcb vcbVar = (vcb) fg9Var;
                if (vcbVar.M) {
                    vcbVar.b(canvas, this);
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
