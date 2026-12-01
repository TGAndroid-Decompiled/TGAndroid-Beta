package defpackage;

import android.view.ViewTreeObserver;
public final class up1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 1;
    public boolean b;
    public final Object c;
    public final Object d;

    public up1(jc5 jc5Var, zd2 zd2Var, boolean z) {
        this.d = jc5Var;
        this.c = zd2Var;
        this.b = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ov1 ov1Var = (ov1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                er1 er1Var = ov1Var.p1;
                if (er1Var != null) {
                    er1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return ov1Var.N6();
            default:
                jc5 jc5Var = (jc5) obj2;
                sb5 sb5Var = jc5Var.F1;
                sb5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                jc5Var.e4 = null;
                zd2 zd2Var = (zd2) obj;
                jc5Var.P3.h(zd2Var);
                if (jc5Var.h2) {
                    jc5Var.h2 = false;
                    jc5Var.y0(true);
                    if (this.b && zd2Var != null) {
                        sb5Var.z0(0);
                    }
                    jc5Var.h2 = true;
                } else {
                    jc5Var.y0(true);
                }
                jc5Var.b.requestLayout();
                return false;
        }
    }

    public up1(ov1 ov1Var, ViewTreeObserver viewTreeObserver) {
        this.d = ov1Var;
        this.c = viewTreeObserver;
    }
}
