package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class p5b extends unc {
    public boolean W;
    public final s6b a0;

    public p5b(s6b s6bVar, Activity activity) {
        super(activity, null);
        this.a0 = s6bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            s6b s6bVar = this.a0;
            if (s6bVar.k0 != null) {
                View currentView = getCurrentView();
                wj1 wj1Var = s6bVar.k0;
                if (currentView == wj1Var) {
                    boolean H = wj1Var.H(motionEvent.getX() - s6bVar.k0.getX(), motionEvent.getY() - s6bVar.k0.getY());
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
        s6b s6bVar = this.a0;
        s6bVar.o0(s6bVar.i0.getCurrentPosition(), true);
        s6bVar.p0(false, 0.0f);
    }

    @Override
    public final void v(boolean z) {
        s6b s6bVar = this.a0;
        float positionAnimated = s6bVar.i0.getPositionAnimated();
        s6bVar.p0(!z, positionAnimated);
        if (!z) {
            s6bVar.o0(Math.round(positionAnimated), true);
        }
    }
}
