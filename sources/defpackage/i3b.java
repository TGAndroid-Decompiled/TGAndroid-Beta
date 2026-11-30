package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class i3b extends mlc {
    public boolean W;
    public final k4b a0;

    public i3b(k4b k4bVar, Activity activity) {
        super(activity, null);
        this.a0 = k4bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            k4b k4bVar = this.a0;
            if (k4bVar.k0 != null) {
                View currentView = getCurrentView();
                kj1 kj1Var = k4bVar.k0;
                if (currentView == kj1Var) {
                    boolean H = kj1Var.H(motionEvent.getX() - k4bVar.k0.getX(), motionEvent.getY() - k4bVar.k0.getY());
                    kj1Var.Q0 = H;
                    if (H && kj1Var.a1.b.canScrollHorizontally(-1)) {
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
        k4b k4bVar = this.a0;
        k4bVar.n0(k4bVar.i0.getCurrentPosition(), true);
        k4bVar.o0(false, 0.0f);
    }

    @Override
    public final void x(boolean z) {
        k4b k4bVar = this.a0;
        float positionAnimated = k4bVar.i0.getPositionAnimated();
        k4bVar.o0(!z, positionAnimated);
        if (!z) {
            k4bVar.n0(Math.round(positionAnimated), true);
        }
    }
}
