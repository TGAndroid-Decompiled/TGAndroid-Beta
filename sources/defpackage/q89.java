package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class q89 extends d89 {
    public final s89 N;

    public q89(s89 s89Var, Activity activity, int i, p89 p89Var) {
        super(activity, i, p89Var);
        this.N = s89Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        s89 s89Var = this.N;
        float min = Math.min(getHeight(), s89Var.w - (getTranslationY() + getTop()));
        l14 l14Var = s89Var.y;
        if (l14Var != null) {
            l14Var.H = min;
        }
        s89Var.L = min;
        if (l14Var != null) {
            l14Var.V = s89Var.s - l14Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        s89 s89Var = this.N;
        g99 g99Var = s89Var.d;
        if (g99Var != null && (g99Var.m1 > 0.5f || g99Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                g99 g99Var2 = s89Var.d;
                g99Var2.m1 = 0.0f;
                g99Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
