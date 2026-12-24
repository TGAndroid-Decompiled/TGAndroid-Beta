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
                    ml2Var.p(x, y);
                    if ((this.a & 4) != 0) {
                        ml2Var.O1(view, x, y);
                        return true;
                    }
                    if (ml2Var.j0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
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
        if (ml2Var.h1(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            ml2Var.u0();
            if (ml2Var.o2() && view != null) {
                if (((jc2) this.e) == null) {
                    this.a |= 2;
                    jc2 jc2Var = new jc2(this, view, (byte) 17);
                    this.e = jc2Var;
                    view.postDelayed(jc2Var, ml2Var.getLongPressDuration());
                    return true;
                }
                ad5.h();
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
            jc2 jc2Var = (jc2) this.e;
            if (jc2Var != null) {
                view.removeCallbacks(jc2Var);
                this.e = null;
            } else {
                ad5.h();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            ml2Var.u(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            ml2Var.n(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            ml2Var.C0();
            this.a &= -2;
        }
    }
}
