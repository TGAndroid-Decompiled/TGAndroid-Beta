package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
public final class ln2 {
    public int a;
    public float b;
    public float c;
    public Object d;
    public Object e;

    public ln2(kn2 kn2Var) {
        this.d = kn2Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        kn2 kn2Var = (kn2) this.d;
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
                    kn2Var.g(x, y);
                    if ((this.a & 4) != 0) {
                        kn2Var.K(view, x, y);
                        return true;
                    }
                    if (kn2Var.q() && Math.max(Math.abs(this.b - x), Math.abs(this.c - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                        b(view, x, y);
                        return true;
                    }
                    return true;
                }
            } else {
                int i = this.a;
                if ((i & 1) != 0) {
                    if ((i & 4) != 0) {
                        kn2Var.c(view, x, y);
                        this.a &= -5;
                    } else {
                        kn2Var.p(x, y);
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
        if (kn2Var.G(x, y)) {
            this.a |= 1;
            this.b = x;
            this.c = y;
            kn2Var.u();
            if (kn2Var.Q() && view != null) {
                if (((ce2) this.e) == null) {
                    this.a |= 2;
                    ce2 ce2Var = new ce2(this, view, (byte) 19);
                    this.e = ce2Var;
                    view.postDelayed(ce2Var, kn2Var.getLongPressDuration());
                    return true;
                }
                ye5.i();
                return false;
            }
            return true;
        }
        return false;
    }

    public final void b(View view, float f, float f2) {
        kn2 kn2Var = (kn2) this.d;
        int i = this.a;
        if ((i & 2) != 0) {
            this.a = i & (-3);
            ce2 ce2Var = (ce2) this.e;
            if (ce2Var != null) {
                view.removeCallbacks(ce2Var);
                this.e = null;
            } else {
                ye5.i();
                return;
            }
        }
        int i2 = this.a;
        if ((i2 & 8) != 0) {
            this.a = i2 & (-9);
            kn2Var.h(view, f, f2);
        }
        int i3 = this.a;
        if ((i3 & 4) != 0) {
            kn2Var.c(view, f, f2);
            i3 = this.a & (-5);
            this.a = i3;
        }
        if ((i3 & 1) != 0) {
            kn2Var.w();
            this.a &= -2;
        }
    }
}
