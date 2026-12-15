package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class qab extends dtc {
    public boolean W;
    public final sbb a0;

    public qab(sbb sbbVar, Activity activity) {
        super(activity, null);
        this.a0 = sbbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            sbb sbbVar = this.a0;
            if (sbbVar.k0 != null) {
                View currentView = getCurrentView();
                vk1 vk1Var = sbbVar.k0;
                if (currentView == vk1Var) {
                    boolean H = vk1Var.H(motionEvent.getX() - sbbVar.k0.getX(), motionEvent.getY() - sbbVar.k0.getY());
                    vk1Var.Q0 = H;
                    if (H && vk1Var.a1.b.canScrollHorizontally(-1)) {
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
        if (!this.W && B(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void t() {
        sbb sbbVar = this.a0;
        sbbVar.q0(sbbVar.i0.getCurrentPosition(), true);
        sbbVar.r0(false, 0.0f);
    }

    @Override
    public final void w(boolean z) {
        sbb sbbVar = this.a0;
        float positionAnimated = sbbVar.i0.getPositionAnimated();
        sbbVar.r0(!z, positionAnimated);
        if (!z) {
            sbbVar.q0(Math.round(positionAnimated), true);
        }
    }
}
