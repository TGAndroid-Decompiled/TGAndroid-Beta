package defpackage;

import android.view.ViewTreeObserver;
public final class oq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 0;
    public boolean b;
    public final Object c;
    public final Object d;

    public oq1(sf5 sf5Var, af2 af2Var, boolean z) {
        this.d = sf5Var;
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
                sf5 sf5Var = (sf5) obj2;
                bf5 bf5Var = sf5Var.F1;
                bf5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                sf5Var.e4 = null;
                af2 af2Var = (af2) obj;
                sf5Var.P3.h(af2Var);
                if (sf5Var.h2) {
                    sf5Var.h2 = false;
                    sf5Var.y0(true);
                    if (this.b && af2Var != null) {
                        bf5Var.A0(0);
                    }
                    sf5Var.h2 = true;
                } else {
                    sf5Var.y0(true);
                }
                sf5Var.b.requestLayout();
                return false;
        }
    }

    public oq1(gw1 gw1Var, ViewTreeObserver viewTreeObserver) {
        this.d = gw1Var;
        this.c = viewTreeObserver;
    }
}
