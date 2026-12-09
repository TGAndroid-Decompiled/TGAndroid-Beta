package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class f9b extends mrc {
    public boolean W;
    public final hab a0;

    public f9b(hab habVar, Activity activity) {
        super(activity, null);
        this.a0 = habVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            hab habVar = this.a0;
            if (habVar.k0 != null) {
                View currentView = getCurrentView();
                vk1 vk1Var = habVar.k0;
                if (currentView == vk1Var) {
                    boolean H = vk1Var.H(motionEvent.getX() - habVar.k0.getX(), motionEvent.getY() - habVar.k0.getY());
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
        hab habVar = this.a0;
        habVar.p0(habVar.i0.getCurrentPosition(), true);
        habVar.q0(false, 0.0f);
    }

    @Override
    public final void v(boolean z) {
        hab habVar = this.a0;
        float positionAnimated = habVar.i0.getPositionAnimated();
        habVar.q0(!z, positionAnimated);
        if (!z) {
            habVar.p0(Math.round(positionAnimated), true);
        }
    }
}
