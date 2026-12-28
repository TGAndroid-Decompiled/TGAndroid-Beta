package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class g89 extends s79 {
    public final i89 Q;

    public g89(i89 i89Var, Activity activity, int i, f89 f89Var) {
        super(activity, i, f89Var);
        this.Q = i89Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        i89 i89Var = this.Q;
        float min = Math.min(getHeight(), i89Var.w - (getTranslationY() + getTop()));
        g24 g24Var = i89Var.y;
        if (g24Var != null) {
            g24Var.K = min;
        }
        i89Var.O = min;
        if (g24Var != null) {
            g24Var.b0 = i89Var.s - g24Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        i89 i89Var = this.Q;
        w89 w89Var = i89Var.d;
        if (w89Var != null && (w89Var.p1 > 0.5f || w89Var.o1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                w89 w89Var2 = i89Var.d;
                w89Var2.p1 = 0.0f;
                w89Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
