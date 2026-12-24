package defpackage;

import android.view.ViewTreeObserver;
public final class mq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 1;
    public boolean b;
    public final Object c;
    public final Object d;

    public mq1(jg5 jg5Var, af2 af2Var, boolean z) {
        this.d = jg5Var;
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
                zv1 zv1Var = (zv1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                sr1 sr1Var = zv1Var.q1;
                if (sr1Var != null) {
                    sr1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return zv1Var.N6();
            default:
                jg5 jg5Var = (jg5) obj2;
                rf5 rf5Var = jg5Var.F1;
                rf5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                jg5Var.e4 = null;
                af2 af2Var = (af2) obj;
                jg5Var.P3.h(af2Var);
                if (jg5Var.h2) {
                    jg5Var.h2 = false;
                    jg5Var.z0(true);
                    if (this.b && af2Var != null) {
                        rf5Var.B0(0);
                    }
                    jg5Var.h2 = true;
                } else {
                    jg5Var.z0(true);
                }
                jg5Var.b.requestLayout();
                return false;
        }
    }

    public mq1(zv1 zv1Var, ViewTreeObserver viewTreeObserver) {
        this.d = zv1Var;
        this.c = viewTreeObserver;
    }
}
