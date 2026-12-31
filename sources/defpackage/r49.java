package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class r49 extends d49 {
    public final t49 Q;

    public r49(t49 t49Var, Activity activity, int i, q49 q49Var) {
        super(activity, i, q49Var);
        this.Q = t49Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        t49 t49Var = this.Q;
        float min = Math.min(getHeight(), t49Var.w - (getTranslationY() + getTop()));
        n04 n04Var = t49Var.y;
        if (n04Var != null) {
            n04Var.K = min;
        }
        t49Var.O = min;
        if (n04Var != null) {
            n04Var.b0 = t49Var.s - n04Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        t49 t49Var = this.Q;
        h59 h59Var = t49Var.d;
        if (h59Var != null && (h59Var.p1 > 0.5f || h59Var.o1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                h59 h59Var2 = t49Var.d;
                h59Var2.p1 = 0.0f;
                h59Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
