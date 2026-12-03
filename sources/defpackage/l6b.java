package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class l6b extends voc {
    public boolean W;
    public final o7b a0;

    public l6b(o7b o7bVar, Activity activity) {
        super(activity, null);
        this.a0 = o7bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            o7b o7bVar = this.a0;
            if (o7bVar.k0 != null) {
                View currentView = getCurrentView();
                jk1 jk1Var = o7bVar.k0;
                if (currentView == jk1Var) {
                    boolean H = jk1Var.H(motionEvent.getX() - o7bVar.k0.getX(), motionEvent.getY() - o7bVar.k0.getY());
                    jk1Var.Q0 = H;
                    if (H && jk1Var.a1.b.canScrollHorizontally(-1)) {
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
        o7b o7bVar = this.a0;
        o7bVar.p0(o7bVar.i0.getCurrentPosition(), true);
        o7bVar.q0(false, 0.0f);
    }

    @Override
    public final void v(boolean z) {
        o7b o7bVar = this.a0;
        float positionAnimated = o7bVar.i0.getPositionAnimated();
        o7bVar.q0(!z, positionAnimated);
        if (!z) {
            o7bVar.p0(Math.round(positionAnimated), true);
        }
    }
}
