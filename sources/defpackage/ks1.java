package defpackage;

import android.view.ViewTreeObserver;
public final class ks1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 1;
    public boolean b;
    public final Object c;
    public final Object d;

    public ks1(yl5 yl5Var, gh2 gh2Var, boolean z) {
        this.d = yl5Var;
        this.c = gh2Var;
        this.b = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                yx1 yx1Var = (yx1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                qt1 qt1Var = yx1Var.t1;
                if (qt1Var != null) {
                    qt1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return yx1Var.V6();
            default:
                yl5 yl5Var = (yl5) obj2;
                hl5 hl5Var = yl5Var.I1;
                hl5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                yl5Var.h4 = null;
                gh2 gh2Var = (gh2) obj;
                yl5Var.S3.h(gh2Var);
                if (yl5Var.k2) {
                    yl5Var.k2 = false;
                    yl5Var.z0(true);
                    if (this.b && gh2Var != null) {
                        hl5Var.B0(0);
                    }
                    yl5Var.k2 = true;
                } else {
                    yl5Var.z0(true);
                }
                yl5Var.b.requestLayout();
                return false;
        }
    }

    public ks1(yx1 yx1Var, ViewTreeObserver viewTreeObserver) {
        this.d = yx1Var;
        this.c = viewTreeObserver;
    }
}
