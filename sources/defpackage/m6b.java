package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class m6b extends woc {
    public boolean W;
    public final p7b a0;

    public m6b(p7b p7bVar, Activity activity) {
        super(activity, null);
        this.a0 = p7bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            p7b p7bVar = this.a0;
            if (p7bVar.k0 != null) {
                View currentView = getCurrentView();
                kk1 kk1Var = p7bVar.k0;
                if (currentView == kk1Var) {
                    boolean H = kk1Var.H(motionEvent.getX() - p7bVar.k0.getX(), motionEvent.getY() - p7bVar.k0.getY());
                    kk1Var.Q0 = H;
                    if (H && kk1Var.a1.b.canScrollHorizontally(-1)) {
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
        if (!this.W && A(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void t() {
        p7b p7bVar = this.a0;
        p7bVar.p0(p7bVar.i0.getCurrentPosition(), true);
        p7bVar.q0(false, 0.0f);
    }

    @Override
    public final void v(boolean z) {
        p7b p7bVar = this.a0;
        float positionAnimated = p7bVar.i0.getPositionAnimated();
        p7bVar.q0(!z, positionAnimated);
        if (!z) {
            p7bVar.p0(Math.round(positionAnimated), true);
        }
    }
}
