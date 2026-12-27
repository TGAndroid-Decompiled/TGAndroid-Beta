package defpackage;

import android.view.ViewTreeObserver;
public final class es1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 1;
    public boolean b;
    public final Object c;
    public final Object d;

    public es1(pl5 pl5Var, xg2 xg2Var, boolean z) {
        this.d = pl5Var;
        this.c = xg2Var;
        this.b = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                rx1 rx1Var = (rx1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                kt1 kt1Var = rx1Var.t1;
                if (kt1Var != null) {
                    kt1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return rx1Var.Y6();
            default:
                pl5 pl5Var = (pl5) obj2;
                yk5 yk5Var = pl5Var.I1;
                yk5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                pl5Var.h4 = null;
                xg2 xg2Var = (xg2) obj;
                pl5Var.S3.h(xg2Var);
                if (pl5Var.k2) {
                    pl5Var.k2 = false;
                    pl5Var.z0(true);
                    if (this.b && xg2Var != null) {
                        yk5Var.B0(0);
                    }
                    pl5Var.k2 = true;
                } else {
                    pl5Var.z0(true);
                }
                pl5Var.b.requestLayout();
                return false;
        }
    }

    public es1(rx1 rx1Var, ViewTreeObserver viewTreeObserver) {
        this.d = rx1Var;
        this.c = viewTreeObserver;
    }
}
