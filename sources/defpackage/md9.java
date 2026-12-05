package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class md9 extends ly4 {
    public View a;
    public final oy5 b;

    public md9(oy5 oy5Var) {
        this.b = oy5Var;
    }

    @Override
    public final boolean a() {
        if (((td9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        td9 td9Var = (td9) this.b.b;
        if (view != null) {
            if (td9Var.U0 != null || td9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                td9Var.q1(view, x, y, true);
                int i = td9Var.N1;
                if (td9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    hd9 hd9Var = td9Var.U0;
                    if (hd9Var != null) {
                        hd9Var.c(i, view);
                    } else {
                        id9 id9Var = td9Var.V0;
                        if (id9Var != null) {
                            id9Var.f(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                ld9 ld9Var = new ld9(this, view, i, x, y);
                td9Var.R1 = ld9Var;
                pl.f3(ld9Var, ViewConfiguration.getPressedStateDuration());
                dw4 dw4Var = td9Var.d1;
                if (dw4Var != null) {
                    pl.r(dw4Var);
                    td9Var.d1 = null;
                    td9Var.M1 = null;
                    td9Var.O1 = false;
                    td9Var.t1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        id9 id9Var;
        td9 td9Var = (td9) this.b.b;
        View view = this.a;
        if (view != null && (id9Var = td9Var.V0) != null && id9Var.e0(view)) {
            td9Var.V0.H(this.a, motionEvent.getX(), motionEvent.getY());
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
        td9 td9Var = (td9) this.b.b;
        View view = td9Var.M1;
        if (view != null && (i = td9Var.N1) != -1) {
            jd9 jd9Var = td9Var.W0;
            if (jd9Var == null) {
                kd9 kd9Var = td9Var.X0;
                if (kd9Var != null && kd9Var.mo11f(motionEvent.getX() - td9Var.M1.getX(), motionEvent.getY() - td9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    td9Var.Y0 = true;
                }
            } else if (jd9Var.c(i, view)) {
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
        id9 id9Var;
        View view = this.a;
        if (view != null && (id9Var = ((td9) this.b.b).V0) != null && id9Var.e0(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        td9 td9Var = (td9) this.b.b;
        View view = td9Var.M1;
        if (view != null) {
            id9 id9Var = td9Var.V0;
            if (id9Var != null && id9Var.e0(view)) {
                this.a = td9Var.M1;
                return false;
            }
            b(td9Var.M1, motionEvent);
        }
        return false;
    }
}
