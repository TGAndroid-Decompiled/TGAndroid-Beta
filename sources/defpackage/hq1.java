package defpackage;

import android.view.ViewTreeObserver;
public final class hq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 0;
    public boolean b;
    public final Object c;
    public final Object d;

    public hq1(nd5 nd5Var, me2 me2Var, boolean z) {
        this.d = nd5Var;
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
                nd5 nd5Var = (nd5) obj2;
                vc5 vc5Var = nd5Var.F1;
                vc5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                nd5Var.e4 = null;
                me2 me2Var = (me2) obj;
                nd5Var.P3.h(me2Var);
                if (nd5Var.h2) {
                    nd5Var.h2 = false;
                    nd5Var.y0(true);
                    if (this.b && me2Var != null) {
                        vc5Var.z0(0);
                    }
                    nd5Var.h2 = true;
                } else {
                    nd5Var.y0(true);
                }
                nd5Var.b.requestLayout();
                return false;
        }
    }

    public hq1(bw1 bw1Var, ViewTreeObserver viewTreeObserver) {
        this.d = bw1Var;
        this.c = viewTreeObserver;
    }
}
