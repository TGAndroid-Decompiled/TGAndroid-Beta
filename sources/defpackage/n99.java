package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class n99 extends lw4 {
    public View a;
    public final cw5 b;

    public n99(cw5 cw5Var) {
        this.b = cw5Var;
    }

    @Override
    public final boolean a() {
        if (((u99) this.b.b).X0 != null) {
            return true;
        }
        return false;
    }

    public final void b(View view, MotionEvent motionEvent) {
        u99 u99Var = (u99) this.b.b;
        if (view != null) {
            if (u99Var.U0 != null || u99Var.V0 != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                u99Var.m1(view, x, y, true);
                int i = u99Var.N1;
                if (u99Var.Q1 && i != -1) {
                    try {
                        view.playSoundEffect(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(1);
                    i99 i99Var = u99Var.U0;
                    if (i99Var != null) {
                        i99Var.d(i, view);
                    } else {
                        j99 j99Var = u99Var.V0;
                        if (j99Var != null) {
                            j99Var.h(x - view.getX(), y - view.getY(), i, view);
                        }
                    }
                }
                m99 m99Var = new m99(this, view, i, x, y);
                u99Var.R1 = m99Var;
                hm.d3(m99Var, ViewConfiguration.getPressedStateDuration());
                eu4 eu4Var = u99Var.d1;
                if (eu4Var != null) {
                    hm.r(eu4Var);
                    u99Var.d1 = null;
                    u99Var.M1 = null;
                    u99Var.O1 = false;
                    u99Var.p1(view, motionEvent);
                }
            }
        }
    }

    @Override
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        j99 j99Var;
        u99 u99Var = (u99) this.b.b;
        View view = this.a;
        if (view != null && (j99Var = u99Var.V0) != null && j99Var.u(view)) {
            u99Var.V0.r(this.a, motionEvent.getX(), motionEvent.getY());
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
        u99 u99Var = (u99) this.b.b;
        View view = u99Var.M1;
        if (view != null && (i = u99Var.N1) != -1) {
            k99 k99Var = u99Var.W0;
            if (k99Var == null) {
                l99 l99Var = u99Var.X0;
                if (l99Var != null && l99Var.mo22h(motionEvent.getX() - u99Var.M1.getX(), motionEvent.getY() - u99Var.M1.getY(), i, view)) {
                    try {
                        view.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    view.sendAccessibilityEvent(2);
                    u99Var.Y0 = true;
                }
            } else if (k99Var.d(i, view)) {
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
        j99 j99Var;
        View view = this.a;
        if (view != null && (j99Var = ((u99) this.b.b).V0) != null && j99Var.u(view)) {
            b(this.a, motionEvent);
            this.a = null;
            return true;
        }
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        u99 u99Var = (u99) this.b.b;
        View view = u99Var.M1;
        if (view != null) {
            j99 j99Var = u99Var.V0;
            if (j99Var != null && j99Var.u(view)) {
                this.a = u99Var.M1;
                return false;
            }
            b(u99Var.M1, motionEvent);
        }
        return false;
    }
}
