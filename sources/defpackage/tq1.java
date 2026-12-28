package defpackage;

import android.view.ViewTreeObserver;
public final class tq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 1;
    public boolean b;
    public final Object c;
    public final Object d;

    public tq1(mg5 mg5Var, oe2 oe2Var, boolean z) {
        this.d = mg5Var;
        this.c = oe2Var;
        this.b = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                xr1 xr1Var = yv1Var.t1;
                if (xr1Var != null) {
                    xr1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return yv1Var.Y6();
            default:
                mg5 mg5Var = (mg5) obj2;
                qx qxVar = mg5Var.I1;
                qxVar.getViewTreeObserver().removeOnPreDrawListener(this);
                mg5Var.h4 = null;
                oe2 oe2Var = (oe2) obj;
                mg5Var.S3.h(oe2Var);
                if (mg5Var.k2) {
                    mg5Var.k2 = false;
                    mg5Var.z0(true);
                    if (this.b && oe2Var != null) {
                        qxVar.B0(0);
                    }
                    mg5Var.k2 = true;
                } else {
                    mg5Var.z0(true);
                }
                mg5Var.b.requestLayout();
                return false;
        }
    }

    public tq1(yv1 yv1Var, ViewTreeObserver viewTreeObserver) {
        this.d = yv1Var;
        this.c = viewTreeObserver;
    }
}
