package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class nl2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public nl2(ml2 ml2Var) {
        this.d = ml2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        ml2 ml2Var = (ml2) this.d;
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
                    ml2Var.o(x, y);
                    if ((this.a & 4) != 0) {
                        ml2Var.v1(view, x, y);
                        return true;
                    }
                    if (ml2Var.i0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                        b(view, x, y);
                        return true;
                    }
                    return true;
                }
            } else {
                int i = this.a;
                if ((i & 1) != 0) {
                    if ((i & 4) != 0) {
                        ml2Var.n(view, x, y);
                        this.a &= -5;
                    } else {
                        ml2Var.M(x, y);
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
        if (ml2Var.K0(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            ml2Var.m0();
            if (ml2Var.m2() && view != null) {
                if (((kc2) this.e) == null) {
                    this.a |= 2;
                    kc2 kc2Var = new kc2(this, view, (byte) 17);
                    this.e = kc2Var;
                    view.postDelayed(kc2Var, ml2Var.getLongPressDuration());
                    return true;
                }
                h95.i();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(View view, float f, float f2) {
        ml2 ml2Var = (ml2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            kc2 kc2Var = (kc2) this.e;
            if (kc2Var != null) {
                view.removeCallbacks(kc2Var);
                this.e = null;
            } else {
                h95.i();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            ml2Var.v(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            ml2Var.n(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            ml2Var.r0();
            this.a &= -2;
        }
    }
}
