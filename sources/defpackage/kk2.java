package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class kk2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public kk2(jk2 jk2Var) {
        this.d = jk2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        jk2 jk2Var = (jk2) this.d;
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
                    jk2Var.l(x, y);
                    if ((this.a & 4) != 0) {
                        jk2Var.D1(view, x, y);
                        return true;
                    }
                    if (jk2Var.e0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                        b(view, x, y);
                        return true;
                    }
                    return true;
                }
            } else {
                int i = this.a;
                if ((i & 1) != 0) {
                    if ((i & 4) != 0) {
                        jk2Var.g(view, x, y);
                        this.a &= -5;
                    } else {
                        jk2Var.I(x, y);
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
        if (jk2Var.V0(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            jk2Var.p0();
            if (jk2Var.Y1() && view != null) {
                if (((hb2) this.e) == null) {
                    this.a |= 2;
                    hb2 hb2Var = new hb2(this, view, (byte) 20);
                    this.e = hb2Var;
                    view.postDelayed(hb2Var, jk2Var.getLongPressDuration());
                    return true;
                }
                no5.f();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(View view, float f, float f2) {
        jk2 jk2Var = (jk2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            hb2 hb2Var = (hb2) this.e;
            if (hb2Var != null) {
                view.removeCallbacks(hb2Var);
                this.e = null;
            } else {
                no5.f();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            jk2Var.r(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            jk2Var.g(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            jk2Var.x0();
            this.a &= -2;
        }
    }
}
