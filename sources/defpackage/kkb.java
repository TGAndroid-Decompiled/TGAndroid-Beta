package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class kkb extends z5d {
    public boolean c0;
    public final llb d0;

    public kkb(llb llbVar, Activity activity) {
        super(activity, null);
        this.d0 = llbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            llb llbVar = this.d0;
            if (llbVar.n0 != null) {
                View currentView = getCurrentView();
                pm1 pm1Var = llbVar.n0;
                if (currentView == pm1Var) {
                    boolean H = pm1Var.H(motionEvent.getX() - llbVar.n0.getX(), motionEvent.getY() - llbVar.n0.getY());
                    pm1Var.T0 = H;
                    if (H && pm1Var.d1.b.canScrollHorizontally(-1)) {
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
        llb llbVar = this.d0;
        llbVar.x0(llbVar.l0.getCurrentPosition(), true);
        llbVar.y0(false, 0.0f);
    }

    @Override
    public final void w(boolean z) {
        llb llbVar = this.d0;
        float positionAnimated = llbVar.l0.getPositionAnimated();
        llbVar.y0(!z, positionAnimated);
        if (!z) {
            llbVar.x0(Math.round(positionAnimated), true);
        }
    }
}
