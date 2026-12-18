package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class mib extends p3d {
    public boolean c0;
    public final njb d0;

    public mib(njb njbVar, Activity activity) {
        super(activity, null);
        this.d0 = njbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            njb njbVar = this.d0;
            if (njbVar.n0 != null) {
                View currentView = getCurrentView();
                rl1 rl1Var = njbVar.n0;
                if (currentView == rl1Var) {
                    boolean H = rl1Var.H(motionEvent.getX() - njbVar.n0.getX(), motionEvent.getY() - njbVar.n0.getY());
                    rl1Var.T0 = H;
                    if (H && rl1Var.d1.b.canScrollHorizontally(-1)) {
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
        if (!this.c0 && B(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void u() {
        njb njbVar = this.d0;
        njbVar.w0(njbVar.l0.getCurrentPosition(), true);
        njbVar.x0(false, 0.0f);
    }

    @Override
    public final void w(boolean z) {
        njb njbVar = this.d0;
        float positionAnimated = njbVar.l0.getPositionAnimated();
        njbVar.x0(!z, positionAnimated);
        if (!z) {
            njbVar.w0(Math.round(positionAnimated), true);
        }
    }
}
