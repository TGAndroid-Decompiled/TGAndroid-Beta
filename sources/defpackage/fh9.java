package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class fh9 extends sg9 {
    public final hh9 Q;

    public fh9(hh9 hh9Var, Activity activity, int i, eh9 eh9Var) {
        super(activity, i, eh9Var);
        this.Q = hh9Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hh9 hh9Var = this.Q;
        float min = Math.min(getHeight(), hh9Var.w - (getTranslationY() + getTop()));
        k54 k54Var = hh9Var.y;
        if (k54Var != null) {
            k54Var.K = min;
        }
        hh9Var.O = min;
        if (k54Var != null) {
            k54Var.b0 = hh9Var.s - k54Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        hh9 hh9Var = this.Q;
        vh9 vh9Var = hh9Var.d;
        if (vh9Var != null && (vh9Var.p1 > 0.5f || vh9Var.o1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                vh9 vh9Var2 = hh9Var.d;
                vh9Var2.p1 = 0.0f;
                vh9Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
