package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class kh9 extends xg9 {
    public final mh9 Q;

    public kh9(mh9 mh9Var, Activity activity, int i, jh9 jh9Var) {
        super(activity, i, jh9Var);
        this.Q = mh9Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mh9 mh9Var = this.Q;
        float min = Math.min(getHeight(), mh9Var.w - (getTranslationY() + getTop()));
        q54 q54Var = mh9Var.y;
        if (q54Var != null) {
            q54Var.K = min;
        }
        mh9Var.O = min;
        if (q54Var != null) {
            q54Var.b0 = mh9Var.s - q54Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        mh9 mh9Var = this.Q;
        bi9 bi9Var = mh9Var.d;
        if (bi9Var != null && (bi9Var.p1 > 0.5f || bi9Var.o1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                bi9 bi9Var2 = mh9Var.d;
                bi9Var2.p1 = 0.0f;
                bi9Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
