package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class tk2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public tk2(sk2 sk2Var) {
        this.d = sk2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        sk2 sk2Var = (sk2) this.d;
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
                    sk2Var.m(x, y);
                    if ((this.a & 4) != 0) {
                        sk2Var.D1(view, x, y);
                        return true;
                    }
                    if (sk2Var.e0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                        b(view, x, y);
                        return true;
                    }
                    return true;
                }
            } else {
                int i = this.a;
                if ((i & 1) != 0) {
                    if ((i & 4) != 0) {
                        sk2Var.i(view, x, y);
                        this.a &= -5;
                    } else {
                        sk2Var.I(x, y);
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
        if (sk2Var.V0(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            sk2Var.p0();
            if (sk2Var.Y1() && view != null) {
                if (((yb2) this.e) == null) {
                    this.a |= 2;
                    yb2 yb2Var = new yb2(this, view, (byte) 18);
                    this.e = yb2Var;
                    view.postDelayed(yb2Var, sk2Var.getLongPressDuration());
                    return true;
                }
                w95.h();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(View view, float f, float f2) {
        sk2 sk2Var = (sk2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            yb2 yb2Var = (yb2) this.e;
            if (yb2Var != null) {
                view.removeCallbacks(yb2Var);
                this.e = null;
            } else {
                w95.h();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            sk2Var.s(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            sk2Var.i(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            sk2Var.x0();
            this.a &= -2;
        }
    }
}
