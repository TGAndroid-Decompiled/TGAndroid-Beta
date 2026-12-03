package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class a59 extends m49 {
    public final c59 N;

    public a59(c59 c59Var, Activity activity, int i, z49 z49Var) {
        super(activity, i, z49Var);
        this.N = c59Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        c59 c59Var = this.N;
        float min = Math.min(getHeight(), c59Var.w - (getTranslationY() + getTop()));
        r04 r04Var = c59Var.y;
        if (r04Var != null) {
            r04Var.H = min;
        }
        c59Var.L = min;
        if (r04Var != null) {
            r04Var.V = c59Var.s - r04Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        c59 c59Var = this.N;
        q59 q59Var = c59Var.d;
        if (q59Var != null && (q59Var.m1 > 0.5f || q59Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                q59 q59Var2 = c59Var.d;
                q59Var2.m1 = 0.0f;
                q59Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
