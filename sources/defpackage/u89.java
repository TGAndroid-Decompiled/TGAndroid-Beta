package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class u89 extends h89 {
    public final w89 N;

    public u89(w89 w89Var, Activity activity, int i, t89 t89Var) {
        super(activity, i, t89Var);
        this.N = w89Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        w89 w89Var = this.N;
        float min = Math.min(getHeight(), w89Var.w - (getTranslationY() + getTop()));
        o14 o14Var = w89Var.y;
        if (o14Var != null) {
            o14Var.H = min;
        }
        w89Var.L = min;
        if (o14Var != null) {
            o14Var.V = w89Var.s - o14Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        w89 w89Var = this.N;
        k99 k99Var = w89Var.d;
        if (k99Var != null && (k99Var.m1 > 0.5f || k99Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                k99 k99Var2 = w89Var.d;
                k99Var2.m1 = 0.0f;
                k99Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
