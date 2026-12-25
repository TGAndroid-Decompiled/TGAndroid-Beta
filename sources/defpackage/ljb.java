package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class ljb extends o4d {
    public boolean c0;
    public final mkb d0;

    public ljb(mkb mkbVar, Activity activity) {
        super(activity, null);
        this.d0 = mkbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            mkb mkbVar = this.d0;
            if (mkbVar.n0 != null) {
                View currentView = getCurrentView();
                nm1 nm1Var = mkbVar.n0;
                if (currentView == nm1Var) {
                    boolean H = nm1Var.H(motionEvent.getX() - mkbVar.n0.getX(), motionEvent.getY() - mkbVar.n0.getY());
                    nm1Var.T0 = H;
                    if (H && nm1Var.d1.b.canScrollHorizontally(-1)) {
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
        mkb mkbVar = this.d0;
        mkbVar.x0(mkbVar.l0.getCurrentPosition(), true);
        mkbVar.y0(false, 0.0f);
    }

    @Override
    public final void w(boolean z) {
        mkb mkbVar = this.d0;
        float positionAnimated = mkbVar.l0.getPositionAnimated();
        mkbVar.y0(!z, positionAnimated);
        if (!z) {
            mkbVar.x0(Math.round(positionAnimated), true);
        }
    }
}
