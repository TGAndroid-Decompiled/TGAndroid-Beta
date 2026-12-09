package defpackage;

import android.view.ViewTreeObserver;
public final class sq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 0;
    public boolean b;
    public final Object c;
    public final Object d;

    public sq1(xe5 xe5Var, ve2 ve2Var, boolean z) {
        this.d = xe5Var;
        this.c = ve2Var;
        this.b = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                kw1 kw1Var = (kw1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                cs1 cs1Var = kw1Var.p1;
                if (cs1Var != null) {
                    cs1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return kw1Var.O6();
            default:
                xe5 xe5Var = (xe5) obj2;
                ge5 ge5Var = xe5Var.F1;
                ge5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                xe5Var.e4 = null;
                ve2 ve2Var = (ve2) obj;
                xe5Var.P3.h(ve2Var);
                if (xe5Var.h2) {
                    xe5Var.h2 = false;
                    xe5Var.y0(true);
                    if (this.b && ve2Var != null) {
                        ge5Var.z0(0);
                    }
                    xe5Var.h2 = true;
                } else {
                    xe5Var.y0(true);
                }
                xe5Var.b.requestLayout();
                return false;
        }
    }

    public sq1(kw1 kw1Var, ViewTreeObserver viewTreeObserver) {
        this.d = kw1Var;
        this.c = viewTreeObserver;
    }
}
