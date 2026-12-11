package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class re9 extends ty4 {
    public View a;
    public final vz5 b;

    public re9(vz5 vz5Var) {
        this.b = vz5Var;
    }

    @Override
    public final boolean a() {
        if (((ye9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        ye9 ye9Var = (ye9) this.b.b;
        if (view != null) {
            if (ye9Var.U0 != null || ye9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ye9Var.r1(view, x, y, true);
                int i = ye9Var.N1;
                if (ye9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    me9 me9Var = ye9Var.U0;
                    if (me9Var != null) {
                        me9Var.d(i, view);
                    } else {
                        ne9 ne9Var = ye9Var.V0;
                        if (ne9Var != null) {
                            ne9Var.c(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                qe9 qe9Var = new qe9(this, view, i, x, y);
                ye9Var.R1 = qe9Var;
                am.g3(qe9Var, ViewConfiguration.getPressedStateDuration());
                lw4 lw4Var = ye9Var.d1;
                if (lw4Var != null) {
                    am.r(lw4Var);
                    ye9Var.d1 = null;
                    ye9Var.M1 = null;
                    ye9Var.O1 = false;
                    ye9Var.u1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ne9 ne9Var;
        ye9 ye9Var = (ye9) this.b.b;
        View view = this.a;
        if (view != null && (ne9Var = ye9Var.V0) != null && ne9Var.o0(view)) {
            ye9Var.V0.O(this.a, motionEvent.getX(), motionEvent.getY());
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
        ye9 ye9Var = (ye9) this.b.b;
        View view = ye9Var.M1;
        if (view != null && (i = ye9Var.N1) != -1) {
            oe9 oe9Var = ye9Var.W0;
            if (oe9Var == null) {
                pe9 pe9Var = ye9Var.X0;
                if (pe9Var != null && pe9Var.mo14c(motionEvent.getX() - ye9Var.M1.getX(), motionEvent.getY() - ye9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    ye9Var.Y0 = true;
                }
            } else if (oe9Var.d(i, view)) {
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
        ne9 ne9Var;
        View view = this.a;
        if (view != null && (ne9Var = ((ye9) this.b.b).V0) != null && ne9Var.o0(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ye9 ye9Var = (ye9) this.b.b;
        View view = ye9Var.M1;
        if (view != null) {
            ne9 ne9Var = ye9Var.V0;
            if (ne9Var != null && ne9Var.o0(view)) {
                this.a = ye9Var.M1;
                return false;
            }
            b(ye9Var.M1, motionEvent);
        }
        return false;
    }
}
