package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class nb9 extends hx4 {
    public View a;
    public final ix5 b;

    public nb9(ix5 ix5Var) {
        this.b = ix5Var;
    }

    @Override
    public final boolean a() {
        if (((ub9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        ub9 ub9Var = (ub9) this.b.b;
        if (view != null) {
            if (ub9Var.U0 != null || ub9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                ub9Var.q1(view, x, y, true);
                int i = ub9Var.N1;
                if (ub9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    ib9 ib9Var = ub9Var.U0;
                    if (ib9Var != null) {
                        ib9Var.c(i, view);
                    } else {
                        jb9 jb9Var = ub9Var.V0;
                        if (jb9Var != null) {
                            jb9Var.h(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                mb9 mb9Var = new mb9(this, view, i, x, y);
                ub9Var.R1 = mb9Var;
                gl.e3(mb9Var, ViewConfiguration.getPressedStateDuration());
                av4 av4Var = ub9Var.d1;
                if (av4Var != null) {
                    gl.r(av4Var);
                    ub9Var.d1 = null;
                    ub9Var.M1 = null;
                    ub9Var.O1 = false;
                    ub9Var.t1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        jb9 jb9Var;
        ub9 ub9Var = (ub9) this.b.b;
        View view = this.a;
        if (view != null && (jb9Var = ub9Var.V0) != null && jb9Var.f0(view)) {
            ub9Var.V0.H(this.a, motionEvent.getX(), motionEvent.getY());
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
        ub9 ub9Var = (ub9) this.b.b;
        View view = ub9Var.M1;
        if (view != null && (i = ub9Var.N1) != -1) {
            kb9 kb9Var = ub9Var.W0;
            if (kb9Var == null) {
                lb9 lb9Var = ub9Var.X0;
                if (lb9Var != null && lb9Var.mo23h(motionEvent.getX() - ub9Var.M1.getX(), motionEvent.getY() - ub9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    ub9Var.Y0 = true;
                }
            } else if (kb9Var.c(i, view)) {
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
        jb9 jb9Var;
        View view = this.a;
        if (view != null && (jb9Var = ((ub9) this.b.b).V0) != null && jb9Var.f0(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ub9 ub9Var = (ub9) this.b.b;
        View view = ub9Var.M1;
        if (view != null) {
            jb9 jb9Var = ub9Var.V0;
            if (jb9Var != null && jb9Var.f0(view)) {
                this.a = ub9Var.M1;
                return false;
            }
            b(ub9Var.M1, motionEvent);
        }
        return false;
    }
}
