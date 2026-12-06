package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
public final class s69 extends f69 {
    public final u69 N;

    public s69(u69 u69Var, Activity activity, int i, r69 r69Var) {
        super(activity, i, r69Var);
        this.N = u69Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        u69 u69Var = this.N;
        float min = Math.min(getHeight(), u69Var.w - (getTranslationY() + getTop()));
        v04 v04Var = u69Var.y;
        if (v04Var != null) {
            v04Var.H = min;
        }
        u69Var.L = min;
        if (v04Var != null) {
            v04Var.V = u69Var.s - v04Var.getLeft();
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        u69 u69Var = this.N;
        i79 i79Var = u69Var.d;
        if (i79Var != null && (i79Var.m1 > 0.5f || i79Var.l1 > 0.5f)) {
            if (motionEvent.getActionMasked() == 1) {
                i79 i79Var2 = u69Var.d;
                i79Var2.m1 = 0.0f;
                i79Var2.invalidate();
            }
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
