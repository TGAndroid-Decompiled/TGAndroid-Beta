package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class bl2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public bl2(al2 al2Var) {
        this.d = al2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        al2 al2Var = (al2) this.d;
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
                    al2Var.l(x, y);
                    if ((this.a & 4) != 0) {
                        al2Var.E1(view, x, y);
                        return true;
                    }
                    if (al2Var.d0() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                        b(view, x, y);
                        return true;
                    }
                    return true;
                }
            } else {
                int i = this.a;
                if ((i & 1) != 0) {
                    if ((i & 4) != 0) {
                        al2Var.j(view, x, y);
                        this.a &= -5;
                    } else {
                        al2Var.H(x, y);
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
        if (al2Var.R0(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            al2Var.o0();
            if (al2Var.Y1() && view != null) {
                if (((bc2) this.e) == null) {
                    this.a |= 2;
                    bc2 bc2Var = new bc2(this, view, (byte) 19);
                    this.e = bc2Var;
                    view.postDelayed(bc2Var, al2Var.getLongPressDuration());
                    return true;
                }
                pb5.h();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(View view, float f, float f2) {
        al2 al2Var = (al2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            bc2 bc2Var = (bc2) this.e;
            if (bc2Var != null) {
                view.removeCallbacks(bc2Var);
                this.e = null;
            } else {
                pb5.h();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            al2Var.r(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            al2Var.j(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            al2Var.w0();
            this.a &= -2;
        }
    }
}
