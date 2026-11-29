package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class o3b extends xlc {
    public boolean W;
    public final q4b a0;

    public o3b(q4b q4bVar, Activity activity) {
        super(activity, null);
        this.a0 = q4bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            q4b q4bVar = this.a0;
            if (q4bVar.k0 != null) {
                View currentView = getCurrentView();
                jk1 jk1Var = q4bVar.k0;
                if (currentView == jk1Var) {
                    boolean H = jk1Var.H(motionEvent.getX() - q4bVar.k0.getX(), motionEvent.getY() - q4bVar.k0.getY());
                    jk1Var.Q0 = H;
                    if (H && jk1Var.a1.b.canScrollHorizontally(-1)) {
                        z = true;
                        this.W = z;
                    }
                }
            }
            z = false;
            this.W = z;
        }
        try {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked != 1 && actionMasked != 3) {
                return dispatchTouchEvent;
            }
            this.W = false;
            return dispatchTouchEvent;
        } catch (Throwable th) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.W = false;
            }
            throw th;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.W && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.W && C(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void v() {
        q4b q4bVar = this.a0;
        q4bVar.p0(q4bVar.i0.getCurrentPosition(), true);
        q4bVar.q0(false, 0.0f);
    }

    @Override
    public final void x(boolean z) {
        q4b q4bVar = this.a0;
        float positionAnimated = q4bVar.i0.getPositionAnimated();
        q4bVar.q0(!z, positionAnimated);
        if (!z) {
            q4bVar.p0(Math.round(positionAnimated), true);
        }
    }
}
