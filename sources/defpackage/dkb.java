package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class dkb extends fpe {
    public boolean c0;
    public final elb d0;

    public dkb(elb elbVar, Activity activity) {
        super(activity, null);
        this.d0 = elbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            elb elbVar = this.d0;
            if (elbVar.n0 != null) {
                View currentView = getCurrentView();
                jm1 jm1Var = elbVar.n0;
                if (currentView == jm1Var) {
                    boolean H = jm1Var.H(motionEvent.getX() - elbVar.n0.getX(), motionEvent.getY() - elbVar.n0.getY());
                    jm1Var.T0 = H;
                    if (H && jm1Var.d1.b.canScrollHorizontally(-1)) {
                        z = true;
                        this.c0 = z;
                    }
                }
            }
            z = false;
            this.c0 = z;
        }
        try {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            if (actionMasked != 1 && actionMasked != 3) {
                return dispatchTouchEvent;
            }
            this.c0 = false;
            return dispatchTouchEvent;
        } catch (Throwable th) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.c0 = false;
            }
            throw th;
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.c0 && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.c0 && B(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void t() {
        elb elbVar = this.d0;
        elbVar.x0(elbVar.l0.getCurrentPosition(), true);
        elbVar.y0(false, 0.0f);
    }

    @Override
    public final void v(boolean z) {
        elb elbVar = this.d0;
        float positionAnimated = elbVar.l0.getPositionAnimated();
        elbVar.y0(!z, positionAnimated);
        if (!z) {
            elbVar.x0(Math.round(positionAnimated), true);
        }
    }
}
