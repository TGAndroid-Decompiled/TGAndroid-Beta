package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class sk2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public sk2(rk2 rk2Var) {
        this.d = rk2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        rk2 rk2Var = (rk2) this.d;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && (this.a & 1) != 0) {
                        b(view, x, y);
                        return true;
                    }
                } else if ((this.a & 1) != 0) {
                    rk2Var.m(x, y);
                    if ((this.a & 4) != 0) {
                        rk2Var.E1(view, x, y);
                        return true;
                    }
                    if (rk2Var.e0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                        b(view, x, y);
                        return true;
                    }
                    return true;
                }
            } else {
                int i = this.a;
                if ((i & 1) != 0) {
                    if ((i & 4) != 0) {
                        rk2Var.j(view, x, y);
                        this.a &= -5;
                    } else {
                        rk2Var.I(x, y);
                        if ((this.a & 256) == 0 && view != null) {
                            view.playSoundEffect(0);
                        }
                    }
                    b(view, x, y);
                    return true;
                }
            }
            if ((this.a & 1) == 0) {
                return false;
            }
            return true;
        }
        b(view, x, y);
        if (rk2Var.W0(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            rk2Var.p0();
            if (rk2Var.Z1() && view != null) {
                if (((xb2) this.e) == null) {
                    this.a |= 2;
                    xb2 xb2Var = new xb2(this, view, (byte) 18);
                    this.e = xb2Var;
                    view.postDelayed(xb2Var, rk2Var.getLongPressDuration());
                    return true;
                }
                ea5.h();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(View view, float f, float f2) {
        rk2 rk2Var = (rk2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            xb2 xb2Var = (xb2) this.e;
            if (xb2Var != null) {
                view.removeCallbacks(xb2Var);
                this.e = null;
            } else {
                ea5.h();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            rk2Var.s(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            rk2Var.j(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            rk2Var.w0();
            this.a &= -2;
        }
    }
}
