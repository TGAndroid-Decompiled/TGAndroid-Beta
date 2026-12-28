package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class vk2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public vk2(uk2 uk2Var) {
        this.d = uk2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        uk2 uk2Var = (uk2) this.d;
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
                    uk2Var.m(x, y);
                    if ((this.a & 4) != 0) {
                        uk2Var.r1(view, x, y);
                        return true;
                    }
                    if (uk2Var.V() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                        b(view, x, y);
                        return true;
                    }
                    return true;
                }
            } else {
                int i = this.a;
                if ((i & 1) != 0) {
                    if ((i & 4) != 0) {
                        uk2Var.k(view, x, y);
                        this.a &= -5;
                    } else {
                        uk2Var.I(x, y);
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
        if (uk2Var.E0(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            uk2Var.j0();
            if (uk2Var.H1() && view != null) {
                if (((zb2) this.e) == null) {
                    this.a |= 2;
                    zb2 zb2Var = new zb2(this, view, (byte) 19);
                    this.e = zb2Var;
                    view.postDelayed(zb2Var, uk2Var.getLongPressDuration());
                    return true;
                }
                ua5.i();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(View view, float f, float f2) {
        uk2 uk2Var = (uk2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            zb2 zb2Var = (zb2) this.e;
            if (zb2Var != null) {
                view.removeCallbacks(zb2Var);
                this.e = null;
            } else {
                ua5.i();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            uk2Var.v(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            uk2Var.k(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            uk2Var.o0();
            this.a &= -2;
        }
    }
}
