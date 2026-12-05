package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public abstract class vd9 extends td9 {
    public boolean f3;

    @Override
    public final void N0(Canvas canvas, RectF rectF, long j) {
        super.N0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof ud9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    eab eabVar = (eab) ((ud9) childAt);
                    if (eabVar.M) {
                        eabVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        this.f3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof ud9) {
                ud9 ud9Var = (ud9) getChildAt(i);
                canvas.save();
                canvas.translate(ud9Var.getX(), ud9Var.getY());
                eab eabVar = (eab) ud9Var;
                if (eabVar.M) {
                    eabVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (this.f3) {
            return;
        }
        super.invalidate();
        this.f3 = true;
    }
}
