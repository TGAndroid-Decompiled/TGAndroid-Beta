package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class s5b extends xnc {
    public boolean W;
    public final v6b a0;

    public s5b(v6b v6bVar, Activity activity) {
        super(activity, null);
        this.a0 = v6bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v6b v6bVar = this.a0;
            if (v6bVar.k0 != null) {
                View currentView = getCurrentView();
                wj1 wj1Var = v6bVar.k0;
                if (currentView == wj1Var) {
                    boolean H = wj1Var.H(motionEvent.getX() - v6bVar.k0.getX(), motionEvent.getY() - v6bVar.k0.getY());
                    wj1Var.Q0 = H;
                    if (H && wj1Var.a1.b.canScrollHorizontally(-1)) {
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
        v6b v6bVar = this.a0;
        v6bVar.o0(v6bVar.i0.getCurrentPosition(), true);
        v6bVar.p0(false, 0.0f);
    }

    @Override
    public final void v(boolean z) {
        v6b v6bVar = this.a0;
        float positionAnimated = v6bVar.i0.getPositionAnimated();
        v6bVar.p0(!z, positionAnimated);
        if (!z) {
            v6bVar.o0(Math.round(positionAnimated), true);
        }
    }
}
