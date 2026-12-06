package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class j8b extends tqc {
    public boolean W;
    public final l9b a0;

    public j8b(l9b l9bVar, Activity activity) {
        super(activity, null);
        this.a0 = l9bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            l9b l9bVar = this.a0;
            if (l9bVar.k0 != null) {
                View currentView = getCurrentView();
                pk1 pk1Var = l9bVar.k0;
                if (currentView == pk1Var) {
                    boolean H = pk1Var.H(motionEvent.getX() - l9bVar.k0.getX(), motionEvent.getY() - l9bVar.k0.getY());
                    pk1Var.Q0 = H;
                    if (H && pk1Var.a1.b.canScrollHorizontally(-1)) {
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
        l9b l9bVar = this.a0;
        l9bVar.p0(l9bVar.i0.getCurrentPosition(), true);
        l9bVar.q0(false, 0.0f);
    }

    @Override
    public final void w(boolean z) {
        l9b l9bVar = this.a0;
        float positionAnimated = l9bVar.i0.getPositionAnimated();
        l9bVar.q0(!z, positionAnimated);
        if (!z) {
            l9bVar.p0(Math.round(positionAnimated), true);
        }
    }
}
