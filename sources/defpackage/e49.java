package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class e49 extends r39 {
    public final g49 N;

    public e49(g49 g49Var, Activity activity, int i, d49 d49Var) {
        super(activity, i, d49Var);
        this.N = g49Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        g49 g49Var = this.N;
        float min = Math.min(getHeight(), g49Var.w - (getTranslationY() + getTop()));
        vz3 vz3Var = g49Var.y;
        if (vz3Var != null) {
            vz3Var.H = min;
        }
        g49Var.L = min;
        if (vz3Var != null) {
            vz3Var.V = g49Var.s - vz3Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        g49 g49Var = this.N;
        u49 u49Var = g49Var.d;
        if (u49Var != null && (u49Var.m1 > 0.5f || u49Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                u49 u49Var2 = g49Var.d;
                u49Var2.m1 = 0.0f;
                u49Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
