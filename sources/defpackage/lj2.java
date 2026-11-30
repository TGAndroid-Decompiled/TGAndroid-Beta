package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class lj2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public lj2(kj2 kj2Var) {
        this.d = kj2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        kj2 kj2Var = (kj2) this.d;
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
                    kj2Var.n(x, y);
                    if ((this.a & 4) != 0) {
                        kj2Var.D1(view, x, y);
                        return true;
                    }
                    if (kj2Var.e0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                        b(view, x, y);
                        return true;
                    }
                    return true;
                }
            } else {
                int i = this.a;
                if ((i & 1) != 0) {
                    if ((i & 4) != 0) {
                        kj2Var.j(view, x, y);
                        this.a &= -5;
                    } else {
                        kj2Var.I(x, y);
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
        if (kj2Var.T0(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            kj2Var.p0();
            if (kj2Var.Y1() && view != null) {
                if (((la2) this.e) == null) {
                    this.a |= 2;
                    la2 la2Var = new la2(this, view, (byte) 19);
                    this.e = la2Var;
                    view.postDelayed(la2Var, kj2Var.getLongPressDuration());
                    return true;
                }
                kr5.f();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(View view, float f, float f2) {
        kj2 kj2Var = (kj2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            la2 la2Var = (la2) this.e;
            if (la2Var != null) {
                view.removeCallbacks(la2Var);
                this.e = null;
            } else {
                kr5.f();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            kj2Var.s(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            kj2Var.j(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            kj2Var.x0();
            this.a &= -2;
        }
    }
}
