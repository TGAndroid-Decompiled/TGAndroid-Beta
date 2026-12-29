package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class sab extends qjf {
    public boolean c0;
    public final sbb d0;

    public sab(sbb sbbVar, Activity activity) {
        super(activity, null);
        this.d0 = sbbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            sbb sbbVar = this.d0;
            if (sbbVar.n0 != null) {
                View currentView = getCurrentView();
                zk1 zk1Var = sbbVar.n0;
                if (currentView == zk1Var) {
                    boolean H = zk1Var.H(motionEvent.getX() - sbbVar.n0.getX(), motionEvent.getY() - sbbVar.n0.getY());
                    zk1Var.T0 = H;
                    if (H && zk1Var.d1.b.canScrollHorizontally(-1)) {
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
    public final void u() {
        sbb sbbVar = this.d0;
        sbbVar.x0(sbbVar.l0.getCurrentPosition(), true);
        sbbVar.y0(false, 0.0f);
    }

    @Override
    public final void w(boolean z) {
        sbb sbbVar = this.d0;
        float positionAnimated = sbbVar.l0.getPositionAnimated();
        sbbVar.y0(!z, positionAnimated);
        if (!z) {
            sbbVar.x0(Math.round(positionAnimated), true);
        }
    }
}
