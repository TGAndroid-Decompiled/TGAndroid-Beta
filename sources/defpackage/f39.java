package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class f39 extends r29 {
    public final h39 N;

    public f39(h39 h39Var, Activity activity, int i, e39 e39Var) {
        super(activity, i, e39Var);
        this.N = h39Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        h39 h39Var = this.N;
        float min = Math.min(getHeight(), h39Var.w - (getTranslationY() + getTop()));
        zy3 zy3Var = h39Var.y;
        if (zy3Var != null) {
            zy3Var.H = min;
        }
        h39Var.L = min;
        if (zy3Var != null) {
            zy3Var.V = h39Var.s - zy3Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        h39 h39Var = this.N;
        v39 v39Var = h39Var.d;
        if (v39Var != null && (v39Var.m1 > 0.5f || v39Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                v39 v39Var2 = h39Var.d;
                v39Var2.m1 = 0.0f;
                v39Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
