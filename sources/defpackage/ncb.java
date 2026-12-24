package defpackage;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
public final class ncb extends owc {
    public boolean W;
    public final pdb a0;

    public ncb(pdb pdbVar, Activity activity) {
        super(activity, null);
        this.a0 = pdbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            pdb pdbVar = this.a0;
            if (pdbVar.k0 != null) {
                View currentView = getCurrentView();
                sk1 sk1Var = pdbVar.k0;
                if (currentView == sk1Var) {
                    boolean H = sk1Var.H(motionEvent.getX() - pdbVar.k0.getX(), motionEvent.getY() - pdbVar.k0.getY());
                    sk1Var.Q0 = H;
                    if (H && sk1Var.a1.b.canScrollHorizontally(-1)) {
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
    public final void u() {
        pdb pdbVar = this.a0;
        pdbVar.q0(pdbVar.i0.getCurrentPosition(), true);
        pdbVar.r0(false, 0.0f);
    }

    @Override
    public final void w(boolean z) {
        pdb pdbVar = this.a0;
        float positionAnimated = pdbVar.i0.getPositionAnimated();
        pdbVar.r0(!z, positionAnimated);
        if (!z) {
            pdbVar.q0(Math.round(positionAnimated), true);
        }
    }
}
