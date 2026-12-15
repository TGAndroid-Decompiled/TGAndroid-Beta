package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class tf9 extends hz4 {
    public View a;
    public final r06 b;

    public tf9(r06 r06Var) {
        this.b = r06Var;
    }

    @Override
    public final boolean a() {
        if (((ag9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        ag9 ag9Var = (ag9) this.b.b;
        if (view != null) {
            if (ag9Var.U0 != null || ag9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ag9Var.r1(view, x, y, true);
                int i = ag9Var.N1;
                if (ag9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    of9 of9Var = ag9Var.U0;
                    if (of9Var != null) {
                        of9Var.c(i, view);
                    } else {
                        pf9 pf9Var = ag9Var.V0;
                        if (pf9Var != null) {
                            pf9Var.g(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                sf9 sf9Var = new sf9(this, view, i, x, y);
                ag9Var.R1 = sf9Var;
                bm.g3(sf9Var, ViewConfiguration.getPressedStateDuration());
                yw4 yw4Var = ag9Var.d1;
                if (yw4Var != null) {
                    bm.r(yw4Var);
                    ag9Var.d1 = null;
                    ag9Var.M1 = null;
                    ag9Var.O1 = false;
                    ag9Var.u1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        pf9 pf9Var;
        ag9 ag9Var = (ag9) this.b.b;
        View view = this.a;
        if (view != null && (pf9Var = ag9Var.V0) != null && pf9Var.z(view)) {
            ag9Var.V0.l(this.a, motionEvent.getX(), motionEvent.getY());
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
        ag9 ag9Var = (ag9) this.b.b;
        View view = ag9Var.M1;
        if (view != null && (i = ag9Var.N1) != -1) {
            qf9 qf9Var = ag9Var.W0;
            if (qf9Var == null) {
                rf9 rf9Var = ag9Var.X0;
                if (rf9Var != null && rf9Var.mo23g(motionEvent.getX() - ag9Var.M1.getX(), motionEvent.getY() - ag9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    ag9Var.Y0 = true;
                }
            } else if (qf9Var.c(i, view)) {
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
        pf9 pf9Var;
        View view = this.a;
        if (view != null && (pf9Var = ((ag9) this.b.b).V0) != null && pf9Var.z(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ag9 ag9Var = (ag9) this.b.b;
        View view = ag9Var.M1;
        if (view != null) {
            pf9 pf9Var = ag9Var.V0;
            if (pf9Var != null && pf9Var.z(view)) {
                this.a = ag9Var.M1;
                return false;
            }
            b(ag9Var.M1, motionEvent);
        }
        return false;
    }
}
