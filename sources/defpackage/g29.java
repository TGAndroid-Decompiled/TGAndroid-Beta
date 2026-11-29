package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class g29 extends s19 {
    public final i29 N;

    public g29(i29 i29Var, Activity activity, int i, f29 f29Var) {
        super(activity, i, f29Var);
        this.N = i29Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        i29 i29Var = this.N;
        float min = Math.min(getHeight(), i29Var.w - (getTranslationY() + getTop()));
        sz3 sz3Var = i29Var.y;
        if (sz3Var != null) {
            sz3Var.H = min;
        }
        i29Var.L = min;
        if (sz3Var != null) {
            sz3Var.V = i29Var.s - sz3Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        i29 i29Var = this.N;
        w29 w29Var = i29Var.d;
        if (w29Var != null && (w29Var.m1 > 0.5f || w29Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                w29 w29Var2 = i29Var.d;
                w29Var2.m1 = 0.0f;
                w29Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
