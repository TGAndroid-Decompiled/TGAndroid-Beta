package defpackage;

import android.view.ViewTreeObserver;
public final class hq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 0;
    public boolean b;
    public final Object c;
    public final Object d;

    public hq1(ed5 ed5Var, me2 me2Var, boolean z) {
        this.d = ed5Var;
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
                ed5 ed5Var = (ed5) obj2;
                mc5 mc5Var = ed5Var.F1;
                mc5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ed5Var.e4 = null;
                me2 me2Var = (me2) obj;
                ed5Var.P3.h(me2Var);
                if (ed5Var.h2) {
                    ed5Var.h2 = false;
                    ed5Var.y0(true);
                    if (this.b && me2Var != null) {
                        mc5Var.z0(0);
                    }
                    ed5Var.h2 = true;
                } else {
                    ed5Var.y0(true);
                }
                ed5Var.b.requestLayout();
                return false;
        }
    }

    public hq1(bw1 bw1Var, ViewTreeObserver viewTreeObserver) {
        this.d = bw1Var;
        this.c = viewTreeObserver;
    }
}
