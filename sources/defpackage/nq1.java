package defpackage;

import android.view.ViewTreeObserver;
public final class nq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 0;
    public boolean b;
    public final Object c;
    public final Object d;

    public nq1(td5 td5Var, re2 re2Var, boolean z) {
        this.d = td5Var;
        this.c = re2Var;
        this.b = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                xr1 xr1Var = gw1Var.p1;
                if (xr1Var != null) {
                    xr1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return gw1Var.O6();
            default:
                td5 td5Var = (td5) obj2;
                bd5 bd5Var = td5Var.F1;
                bd5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                td5Var.e4 = null;
                re2 re2Var = (re2) obj;
                td5Var.P3.h(re2Var);
                if (td5Var.h2) {
                    td5Var.h2 = false;
                    td5Var.y0(true);
                    if (this.b && re2Var != null) {
                        bd5Var.z0(0);
                    }
                    td5Var.h2 = true;
                } else {
                    td5Var.y0(true);
                }
                td5Var.b.requestLayout();
                return false;
        }
    }

    public nq1(gw1 gw1Var, ViewTreeObserver viewTreeObserver) {
        this.d = gw1Var;
        this.c = viewTreeObserver;
    }
}
