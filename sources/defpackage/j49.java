package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class j49 extends v39 {
    public final l49 N;

    public j49(l49 l49Var, Activity activity, int i, i49 i49Var) {
        super(activity, i, i49Var);
        this.N = l49Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        l49 l49Var = this.N;
        float min = Math.min(getHeight(), l49Var.w - (getTranslationY() + getTop()));
        vz3 vz3Var = l49Var.y;
        if (vz3Var != null) {
            vz3Var.H = min;
        }
        l49Var.L = min;
        if (vz3Var != null) {
            vz3Var.V = l49Var.s - vz3Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        l49 l49Var = this.N;
        z49 z49Var = l49Var.d;
        if (z49Var != null && (z49Var.m1 > 0.5f || z49Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                z49 z49Var2 = l49Var.d;
                z49Var2.m1 = 0.0f;
                z49Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
