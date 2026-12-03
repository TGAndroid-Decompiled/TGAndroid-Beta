package defpackage;

import android.view.ViewTreeObserver;
public final class iq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 0;
    public boolean b;
    public final Object c;
    public final Object d;

    public iq1(fd5 fd5Var, ne2 ne2Var, boolean z) {
        this.d = fd5Var;
        this.c = ne2Var;
        this.b = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                cw1 cw1Var = (cw1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                sr1 sr1Var = cw1Var.p1;
                if (sr1Var != null) {
                    sr1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return cw1Var.O6();
            default:
                fd5 fd5Var = (fd5) obj2;
                nc5 nc5Var = fd5Var.F1;
                nc5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                fd5Var.e4 = null;
                ne2 ne2Var = (ne2) obj;
                fd5Var.P3.h(ne2Var);
                if (fd5Var.h2) {
                    fd5Var.h2 = false;
                    fd5Var.y0(true);
                    if (this.b && ne2Var != null) {
                        nc5Var.z0(0);
                    }
                    fd5Var.h2 = true;
                } else {
                    fd5Var.y0(true);
                }
                fd5Var.b.requestLayout();
                return false;
        }
    }

    public iq1(cw1 cw1Var, ViewTreeObserver viewTreeObserver) {
        this.d = cw1Var;
        this.c = viewTreeObserver;
    }
}
