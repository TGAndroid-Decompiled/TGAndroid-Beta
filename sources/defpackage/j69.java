package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class j69 extends w59 {
    public final l69 N;

    public j69(l69 l69Var, Activity activity, int i, i69 i69Var) {
        super(activity, i, i69Var);
        this.N = l69Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        l69 l69Var = this.N;
        float min = Math.min(getHeight(), l69Var.w - (getTranslationY() + getTop()));
        r04 r04Var = l69Var.y;
        if (r04Var != null) {
            r04Var.H = min;
        }
        l69Var.L = min;
        if (r04Var != null) {
            r04Var.V = l69Var.s - r04Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        l69 l69Var = this.N;
        z69 z69Var = l69Var.d;
        if (z69Var != null && (z69Var.m1 > 0.5f || z69Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                z69 z69Var2 = l69Var.d;
                z69Var2.m1 = 0.0f;
                z69Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
