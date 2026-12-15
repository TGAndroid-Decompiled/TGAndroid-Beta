package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class t89 extends g89 {
    public final v89 N;

    public t89(v89 v89Var, Activity activity, int i, s89 s89Var) {
        super(activity, i, s89Var);
        this.N = v89Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        v89 v89Var = this.N;
        float min = Math.min(getHeight(), v89Var.w - (getTranslationY() + getTop()));
        n14 n14Var = v89Var.y;
        if (n14Var != null) {
            n14Var.H = min;
        }
        v89Var.L = min;
        if (n14Var != null) {
            n14Var.V = v89Var.s - n14Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        v89 v89Var = this.N;
        j99 j99Var = v89Var.d;
        if (j99Var != null && (j99Var.m1 > 0.5f || j99Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                j99 j99Var2 = v89Var.d;
                j99Var2.m1 = 0.0f;
                j99Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
