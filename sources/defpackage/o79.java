package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class o79 extends c79 {
    public final r79 N;

    public o79(r79 r79Var, Activity activity, int i, n79 n79Var) {
        super(activity, i, n79Var);
        this.N = r79Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        r79 r79Var = this.N;
        float min = Math.min(getHeight(), r79Var.w - (getTranslationY() + getTop()));
        y04 y04Var = r79Var.y;
        if (y04Var != null) {
            y04Var.H = min;
        }
        r79Var.L = min;
        if (y04Var != null) {
            y04Var.V = r79Var.s - y04Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        r79 r79Var = this.N;
        f89 f89Var = r79Var.d;
        if (f89Var != null && (f89Var.m1 > 0.5f || f89Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                f89 f89Var2 = r79Var.d;
                f89Var2.m1 = 0.0f;
                f89Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
