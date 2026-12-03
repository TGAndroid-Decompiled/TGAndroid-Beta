package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class fc9 extends dy4 {
    public View a;
    public final ey5 b;

    public fc9(ey5 ey5Var) {
        this.b = ey5Var;
    }

    @Override
    public final boolean a() {
        if (((mc9) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        mc9 mc9Var = (mc9) this.b.b;
        if (view != null) {
            if (mc9Var.U0 != null || mc9Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                mc9Var.r1(view, x, y, true);
                int i = mc9Var.N1;
                if (mc9Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    ac9 ac9Var = mc9Var.U0;
                    if (ac9Var != null) {
                        ac9Var.c(i, view);
                    } else {
                        bc9 bc9Var = mc9Var.V0;
                        if (bc9Var != null) {
                            bc9Var.h(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                ec9 ec9Var = new ec9(this, view, i, x, y);
                mc9Var.R1 = ec9Var;
                pl.f3(ec9Var, ViewConfiguration.getPressedStateDuration());
                vv4 vv4Var = mc9Var.d1;
                if (vv4Var != null) {
                    pl.r(vv4Var);
                    mc9Var.d1 = null;
                    mc9Var.M1 = null;
                    mc9Var.O1 = false;
                    mc9Var.u1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        bc9 bc9Var;
        mc9 mc9Var = (mc9) this.b.b;
        View view = this.a;
        if (view != null && (bc9Var = mc9Var.V0) != null && bc9Var.f0(view)) {
            mc9Var.V0.J(this.a, motionEvent.getX(), motionEvent.getY());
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
        mc9 mc9Var = (mc9) this.b.b;
        View view = mc9Var.M1;
        if (view != null && (i = mc9Var.N1) != -1) {
            cc9 cc9Var = mc9Var.W0;
            if (cc9Var == null) {
                dc9 dc9Var = mc9Var.X0;
                if (dc9Var != null && dc9Var.mo17h(motionEvent.getX() - mc9Var.M1.getX(), motionEvent.getY() - mc9Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    mc9Var.Y0 = true;
                }
            } else if (cc9Var.c(i, view)) {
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
        bc9 bc9Var;
        View view = this.a;
        if (view != null && (bc9Var = ((mc9) this.b.b).V0) != null && bc9Var.f0(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        mc9 mc9Var = (mc9) this.b.b;
        View view = mc9Var.M1;
        if (view != null) {
            bc9 bc9Var = mc9Var.V0;
            if (bc9Var != null && bc9Var.f0(view)) {
                this.a = mc9Var.M1;
                return false;
            }
            b(mc9Var.M1, motionEvent);
        }
        return false;
    }
}
