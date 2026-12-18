package defpackage;

import android.view.ViewTreeObserver;
public final class lr1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 1;
    public boolean b;
    public final Object c;
    public final Object d;

    public lr1(rk5 rk5Var, cg2 cg2Var, boolean z) {
        this.d = rk5Var;
        this.c = cg2Var;
        this.b = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                zw1 zw1Var = (zw1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                ss1 ss1Var = zw1Var.s1;
                if (ss1Var != null) {
                    ss1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return zw1Var.U6();
            default:
                rk5 rk5Var = (rk5) obj2;
                zj5 zj5Var = rk5Var.I1;
                zj5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                rk5Var.h4 = null;
                cg2 cg2Var = (cg2) obj;
                rk5Var.S3.h(cg2Var);
                if (rk5Var.k2) {
                    rk5Var.k2 = false;
                    rk5Var.x0(true);
                    if (this.b && cg2Var != null) {
                        zj5Var.B0(0);
                    }
                    rk5Var.k2 = true;
                } else {
                    rk5Var.x0(true);
                }
                rk5Var.b.requestLayout();
                return false;
        }
    }

    public lr1(zw1 zw1Var, ViewTreeObserver viewTreeObserver) {
        this.d = zw1Var;
        this.c = viewTreeObserver;
    }
}
