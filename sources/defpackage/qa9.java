package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class qa9 extends ea9 {
    public final sa9 N;

    public qa9(sa9 sa9Var, Activity activity, int i, pa9 pa9Var) {
        super(activity, i, pa9Var);
        this.N = sa9Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        sa9 sa9Var = this.N;
        float min = Math.min(getHeight(), sa9Var.w - (getTranslationY() + getTop()));
        n14 n14Var = sa9Var.y;
        if (n14Var != null) {
            n14Var.H = min;
        }
        sa9Var.L = min;
        if (n14Var != null) {
            n14Var.V = sa9Var.s - n14Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        sa9 sa9Var = this.N;
        hb9 hb9Var = sa9Var.d;
        if (hb9Var != null && (hb9Var.m1 > 0.5f || hb9Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                hb9 hb9Var2 = sa9Var.d;
                hb9Var2.m1 = 0.0f;
                hb9Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
