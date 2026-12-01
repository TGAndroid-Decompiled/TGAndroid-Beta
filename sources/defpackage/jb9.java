package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class jb9 extends hx4 {
    public View a;
    public final ix5 b;

    public jb9(ix5 ix5Var) {
        this.b = ix5Var;
    }

    @Override
    public final boolean a() {
        if (((qb9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        qb9 qb9Var = (qb9) this.b.b;
        if (view != null) {
            if (qb9Var.U0 != null || qb9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                qb9Var.q1(view, x, y, true);
                int i = qb9Var.N1;
                if (qb9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    eb9 eb9Var = qb9Var.U0;
                    if (eb9Var != null) {
                        eb9Var.c(i, view);
                    } else {
                        fb9 fb9Var = qb9Var.V0;
                        if (fb9Var != null) {
                            fb9Var.h(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                ib9 ib9Var = new ib9(this, view, i, x, y);
                qb9Var.R1 = ib9Var;
                gl.e3(ib9Var, ViewConfiguration.getPressedStateDuration());
                av4 av4Var = qb9Var.d1;
                if (av4Var != null) {
                    gl.r(av4Var);
                    qb9Var.d1 = null;
                    qb9Var.M1 = null;
                    qb9Var.O1 = false;
                    qb9Var.t1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        fb9 fb9Var;
        qb9 qb9Var = (qb9) this.b.b;
        View view = this.a;
        if (view != null && (fb9Var = qb9Var.V0) != null && fb9Var.f0(view)) {
            qb9Var.V0.H(this.a, motionEvent.getX(), motionEvent.getY());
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
        qb9 qb9Var = (qb9) this.b.b;
        View view = qb9Var.M1;
        if (view != null && (i = qb9Var.N1) != -1) {
            gb9 gb9Var = qb9Var.W0;
            if (gb9Var == null) {
                hb9 hb9Var = qb9Var.X0;
                if (hb9Var != null && hb9Var.mo21h(motionEvent.getX() - qb9Var.M1.getX(), motionEvent.getY() - qb9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    qb9Var.Y0 = true;
                }
            } else if (gb9Var.c(i, view)) {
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
        fb9 fb9Var;
        View view = this.a;
        if (view != null && (fb9Var = ((qb9) this.b.b).V0) != null && fb9Var.f0(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        qb9 qb9Var = (qb9) this.b.b;
        View view = qb9Var.M1;
        if (view != null) {
            fb9 fb9Var = qb9Var.V0;
            if (fb9Var != null && fb9Var.f0(view)) {
                this.a = qb9Var.M1;
                return false;
            }
            b(qb9Var.M1, motionEvent);
        }
        return false;
    }
}
