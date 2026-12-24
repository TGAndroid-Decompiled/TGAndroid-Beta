package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class no9 extends r45 {
    public View a;
    public final h76 b;

    public no9(h76 h76Var) {
        this.b = h76Var;
    }

    @Override
    public final boolean a() {
        if (((uo9) this.b.b).a1 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        uo9 uo9Var = (uo9) this.b.b;
        if (view != null) {
            if (uo9Var.X0 != null || uo9Var.Y0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                uo9Var.s1(view, x, y, true);
                int i = uo9Var.Q1;
                if (uo9Var.T1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    io9 io9Var = uo9Var.X0;
                    if (io9Var != null) {
                        io9Var.d(i, view);
                    } else {
                        jo9 jo9Var = uo9Var.Y0;
                        if (jo9Var != null) {
                            jo9Var.f(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                mo9 mo9Var = new mo9(this, view, i, x, y);
                uo9Var.U1 = mo9Var;
                cn.h3(mo9Var, ViewConfiguration.getPressedStateDuration());
                k25 k25Var = uo9Var.g1;
                if (k25Var != null) {
                    cn.r(k25Var);
                    uo9Var.g1 = null;
                    uo9Var.P1 = null;
                    uo9Var.R1 = false;
                    uo9Var.v1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        jo9 jo9Var;
        uo9 uo9Var = (uo9) this.b.b;
        View view = this.a;
        if (view != null && (jo9Var = uo9Var.Y0) != null && jo9Var.G(view)) {
            uo9Var.Y0.x(this.a, motionEvent.getX(), motionEvent.getY());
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
        uo9 uo9Var = (uo9) this.b.b;
        View view = uo9Var.P1;
        if (view != null && (i = uo9Var.Q1) != -1) {
            ko9 ko9Var = uo9Var.Z0;
            if (ko9Var == null) {
                lo9 lo9Var = uo9Var.a1;
                if (lo9Var != null && lo9Var.mo4f(motionEvent.getX() - uo9Var.P1.getX(), motionEvent.getY() - uo9Var.P1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    uo9Var.b1 = true;
                }
            } else if (ko9Var.d(i, view)) {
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
        jo9 jo9Var;
        View view = this.a;
        if (view != null && (jo9Var = ((uo9) this.b.b).Y0) != null && jo9Var.G(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        uo9 uo9Var = (uo9) this.b.b;
        View view = uo9Var.P1;
        if (view != null) {
            jo9 jo9Var = uo9Var.Y0;
            if (jo9Var != null && jo9Var.G(view)) {
                this.a = uo9Var.P1;
                return false;
            }
            b(uo9Var.P1, motionEvent);
        }
        return false;
    }
}
