package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class af9 extends vy4 {
    public View a;
    public final xz5 b;

    public af9(xz5 xz5Var) {
        this.b = xz5Var;
    }

    @Override
    public final boolean a() {
        if (((hf9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        hf9 hf9Var = (hf9) this.b.b;
        if (view != null) {
            if (hf9Var.U0 != null || hf9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                hf9Var.r1(view, x, y, true);
                int i = hf9Var.N1;
                if (hf9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    ve9 ve9Var = hf9Var.U0;
                    if (ve9Var != null) {
                        ve9Var.d(i, view);
                    } else {
                        we9 we9Var = hf9Var.V0;
                        if (we9Var != null) {
                            we9Var.c(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                ze9 ze9Var = new ze9(this, view, i, x, y);
                hf9Var.R1 = ze9Var;
                bm.g3(ze9Var, ViewConfiguration.getPressedStateDuration());
                nw4 nw4Var = hf9Var.d1;
                if (nw4Var != null) {
                    bm.r(nw4Var);
                    hf9Var.d1 = null;
                    hf9Var.M1 = null;
                    hf9Var.O1 = false;
                    hf9Var.u1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        we9 we9Var;
        hf9 hf9Var = (hf9) this.b.b;
        View view = this.a;
        if (view != null && (we9Var = hf9Var.V0) != null && we9Var.p0(view)) {
            hf9Var.V0.Q(this.a, motionEvent.getX(), motionEvent.getY());
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        int i;
        hf9 hf9Var = (hf9) this.b.b;
        View view = hf9Var.M1;
        if (view != null && (i = hf9Var.N1) != -1) {
            xe9 xe9Var = hf9Var.W0;
            if (xe9Var == null) {
                ye9 ye9Var = hf9Var.X0;
                if (ye9Var != null && ye9Var.mo0c(motionEvent.getX() - hf9Var.M1.getX(), motionEvent.getY() - hf9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    hf9Var.Y0 = true;
                }
            } else if (xe9Var.d(i, view)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused2) {
                }
                view.sendAccessibilityEvent(2);
            }
        }
    }

    @Override
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        we9 we9Var;
        View view = this.a;
        if (view != null && (we9Var = ((hf9) this.b.b).V0) != null && we9Var.p0(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        hf9 hf9Var = (hf9) this.b.b;
        View view = hf9Var.M1;
        if (view != null) {
            we9 we9Var = hf9Var.V0;
            if (we9Var != null && we9Var.p0(view)) {
                this.a = hf9Var.M1;
                return false;
            }
            b(hf9Var.M1, motionEvent);
        }
        return false;
    }
}
