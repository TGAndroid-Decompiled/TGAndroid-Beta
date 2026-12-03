package defpackage;

import android.view.ViewTreeObserver;
public final class hq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 0;
    public boolean b;
    public final Object c;
    public final Object d;

    public hq1(dd5 dd5Var, me2 me2Var, boolean z) {
        this.d = dd5Var;
        this.c = me2Var;
        this.b = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                rr1 rr1Var = bw1Var.p1;
                if (rr1Var != null) {
                    rr1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return bw1Var.O6();
            default:
                dd5 dd5Var = (dd5) obj2;
                lc5 lc5Var = dd5Var.F1;
                lc5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                dd5Var.e4 = null;
                me2 me2Var = (me2) obj;
                dd5Var.P3.h(me2Var);
                if (dd5Var.h2) {
                    dd5Var.h2 = false;
                    dd5Var.y0(true);
                    if (this.b && me2Var != null) {
                        lc5Var.z0(0);
                    }
                    dd5Var.h2 = true;
                } else {
                    dd5Var.y0(true);
                }
                dd5Var.b.requestLayout();
                return false;
        }
    }

    public hq1(bw1 bw1Var, ViewTreeObserver viewTreeObserver) {
        this.d = bw1Var;
        this.c = viewTreeObserver;
    }
}
