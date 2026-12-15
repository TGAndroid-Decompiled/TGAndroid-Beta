package defpackage;

import android.view.ViewTreeObserver;
public final class oq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 0;
    public boolean b;
    public final Object c;
    public final Object d;

    public oq1(xf5 xf5Var, af2 af2Var, boolean z) {
        this.d = xf5Var;
        this.c = af2Var;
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
                yr1 yr1Var = gw1Var.p1;
                if (yr1Var != null) {
                    yr1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return gw1Var.N6();
            default:
                xf5 xf5Var = (xf5) obj2;
                gf5 gf5Var = xf5Var.F1;
                gf5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                xf5Var.e4 = null;
                af2 af2Var = (af2) obj;
                xf5Var.P3.h(af2Var);
                if (xf5Var.h2) {
                    xf5Var.h2 = false;
                    xf5Var.y0(true);
                    if (this.b && af2Var != null) {
                        gf5Var.A0(0);
                    }
                    xf5Var.h2 = true;
                } else {
                    xf5Var.y0(true);
                }
                xf5Var.b.requestLayout();
                return false;
        }
    }

    public oq1(gw1 gw1Var, ViewTreeObserver viewTreeObserver) {
        this.d = gw1Var;
        this.c = viewTreeObserver;
    }
}
