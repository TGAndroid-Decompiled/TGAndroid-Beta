package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class o4b extends umc {
    public boolean W;
    public final q5b a0;

    public o4b(q5b q5bVar, Activity activity) {
        super(activity, null);
        this.a0 = q5bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            q5b q5bVar = this.a0;
            if (q5bVar.k0 != null) {
                View currentView = getCurrentView();
                kj1 kj1Var = q5bVar.k0;
                if (currentView == kj1Var) {
                    boolean H = kj1Var.H(motionEvent.getX() - q5bVar.k0.getX(), motionEvent.getY() - q5bVar.k0.getY());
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
        q5b q5bVar = this.a0;
        q5bVar.o0(q5bVar.i0.getCurrentPosition(), true);
        q5bVar.p0(false, 0.0f);
    }

    @Override
    public final void x(boolean z) {
        q5b q5bVar = this.a0;
        float positionAnimated = q5bVar.i0.getPositionAnimated();
        q5bVar.p0(!z, positionAnimated);
        if (!z) {
            q5bVar.o0(Math.round(positionAnimated), true);
        }
    }
}
