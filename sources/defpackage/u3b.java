package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class u3b extends urf {
    public boolean c0;
    public final t4b d0;

    public u3b(t4b t4bVar, Activity activity) {
        super(activity, null);
        this.d0 = t4bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            t4b t4bVar = this.d0;
            if (t4bVar.n0 != null) {
                View currentView = getCurrentView();
                gk1 gk1Var = t4bVar.n0;
                if (currentView == gk1Var) {
                    boolean H = gk1Var.H(motionEvent.getX() - t4bVar.n0.getX(), motionEvent.getY() - t4bVar.n0.getY());
                    gk1Var.T0 = H;
                    if (H && gk1Var.d1.b.canScrollHorizontally(-1)) {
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
        if (!this.c0 && z(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void s() {
        t4b t4bVar = this.d0;
        t4bVar.w0(t4bVar.l0.getCurrentPosition(), true);
        t4bVar.x0(false, 0.0f);
    }

    @Override
    public final void u(boolean z) {
        t4b t4bVar = this.d0;
        float positionAnimated = t4bVar.l0.getPositionAnimated();
        t4bVar.x0(!z, positionAnimated);
        if (!z) {
            t4bVar.w0(Math.round(positionAnimated), true);
        }
    }
}
