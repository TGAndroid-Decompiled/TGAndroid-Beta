package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class mj2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public mj2(lj2 lj2Var) {
        this.d = lj2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        lj2 lj2Var = (lj2) this.d;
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
                    lj2Var.l(x, y);
                    if ((this.a & 4) != 0) {
                        lj2Var.D1(view, x, y);
                        return true;
                    }
                    if (lj2Var.e0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                        b(view, x, y);
                        return true;
                    }
                    return true;
                }
            } else {
                int i = this.a;
                if ((i & 1) != 0) {
                    if ((i & 4) != 0) {
                        lj2Var.g(view, x, y);
                        this.a &= -5;
                    } else {
                        lj2Var.I(x, y);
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
        if (lj2Var.T0(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            lj2Var.p0();
            if (lj2Var.Y1() && view != null) {
                if (((ma2) this.e) == null) {
                    this.a |= 2;
                    ma2 ma2Var = new ma2(this, view, (byte) 19);
                    this.e = ma2Var;
                    view.postDelayed(ma2Var, lj2Var.getLongPressDuration());
                    return true;
                }
                d85.g();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(View view, float f, float f2) {
        lj2 lj2Var = (lj2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            ma2 ma2Var = (ma2) this.e;
            if (ma2Var != null) {
                view.removeCallbacks(ma2Var);
                this.e = null;
            } else {
                d85.g();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            lj2Var.r(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            lj2Var.g(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            lj2Var.x0();
            this.a &= -2;
        }
    }
}
