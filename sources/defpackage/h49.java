package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class h49 extends u39 {
    public final j49 N;

    public h49(j49 j49Var, Activity activity, int i, g49 g49Var) {
        super(activity, i, g49Var);
        this.N = j49Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        j49 j49Var = this.N;
        float min = Math.min(getHeight(), j49Var.w - (getTranslationY() + getTop()));
        wz3 wz3Var = j49Var.y;
        if (wz3Var != null) {
            wz3Var.H = min;
        }
        j49Var.L = min;
        if (wz3Var != null) {
            wz3Var.V = j49Var.s - wz3Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        j49 j49Var = this.N;
        x49 x49Var = j49Var.d;
        if (x49Var != null && (x49Var.m1 > 0.5f || x49Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                x49 x49Var2 = j49Var.d;
                x49Var2.m1 = 0.0f;
                x49Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
