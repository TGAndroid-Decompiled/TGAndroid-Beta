package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class lg9 extends xf9 {
    public final ng9 Q;

    public lg9(ng9 ng9Var, Activity activity, int i, kg9 kg9Var) {
        super(activity, i, kg9Var);
        this.Q = ng9Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ng9 ng9Var = this.Q;
        float min = Math.min(getHeight(), ng9Var.w - (getTranslationY() + getTop()));
        o54 o54Var = ng9Var.y;
        if (o54Var != null) {
            o54Var.K = min;
        }
        ng9Var.O = min;
        if (o54Var != null) {
            o54Var.b0 = ng9Var.s - o54Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ng9 ng9Var = this.Q;
        bh9 bh9Var = ng9Var.d;
        if (bh9Var != null && (bh9Var.p1 > 0.5f || bh9Var.o1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                bh9 bh9Var2 = ng9Var.d;
                bh9Var2.p1 = 0.0f;
                bh9Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
