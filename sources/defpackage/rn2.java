package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class rn2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public rn2(qn2 qn2Var) {
        this.d = qn2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        qn2 qn2Var = (qn2) this.d;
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
                    qn2Var.m(x, y);
                    if ((this.a & 4) != 0) {
                        qn2Var.r0(view, x, y);
                        return true;
                    }
                    if (qn2Var.D() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                        b(view, x, y);
                        return true;
                    }
                    return true;
                }
            } else {
                int i = this.a;
                if ((i & 1) != 0) {
                    if ((i & 4) != 0) {
                        qn2Var.h(view, x, y);
                        this.a &= -5;
                    } else {
                        qn2Var.v(x, y);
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
        if (qn2Var.f0(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            qn2Var.P();
            if (qn2Var.x0() && view != null) {
                if (((je2) this.e) == null) {
                    this.a |= 2;
                    je2 je2Var = new je2(this, view, (byte) 19);
                    this.e = je2Var;
                    view.postDelayed(je2Var, qn2Var.getLongPressDuration());
                    return true;
                }
                bf5.i();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(View view, float f, float f2) {
        qn2 qn2Var = (qn2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            je2 je2Var = (je2) this.e;
            if (je2Var != null) {
                view.removeCallbacks(je2Var);
                this.e = null;
            } else {
                bf5.i();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            qn2Var.q(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            qn2Var.h(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            qn2Var.U();
            this.a &= -2;
        }
    }
}
