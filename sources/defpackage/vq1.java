package defpackage;

import android.view.ViewTreeObserver;
public final class vq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 1;
    public boolean b;
    public final Object c;
    public final Object d;

    public vq1(og5 og5Var, pe2 pe2Var, boolean z) {
        this.d = og5Var;
        this.c = pe2Var;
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
                zr1 zr1Var = yv1Var.t1;
                if (zr1Var != null) {
                    zr1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return yv1Var.Y6();
            default:
                og5 og5Var = (og5) obj2;
                qx qxVar = og5Var.I1;
                qxVar.getViewTreeObserver().removeOnPreDrawListener(this);
                og5Var.h4 = null;
                pe2 pe2Var = (pe2) obj;
                og5Var.S3.h(pe2Var);
                if (og5Var.k2) {
                    og5Var.k2 = false;
                    og5Var.z0(true);
                    if (this.b && pe2Var != null) {
                        qxVar.B0(0);
                    }
                    og5Var.k2 = true;
                } else {
                    og5Var.z0(true);
                }
                og5Var.b.requestLayout();
                return false;
        }
    }

    public vq1(yv1 yv1Var, ViewTreeObserver viewTreeObserver) {
        this.d = yv1Var;
        this.c = viewTreeObserver;
    }
}
