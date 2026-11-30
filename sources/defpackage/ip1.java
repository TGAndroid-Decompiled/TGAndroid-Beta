package defpackage;

import android.view.ViewTreeObserver;
public final class ip1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 0;
    public boolean b;
    public final Object c;
    public final Object d;

    public ip1(ha5 ha5Var, ed2 ed2Var, boolean z) {
        this.d = ha5Var;
        this.c = ed2Var;
        this.b = z;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj2;
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) obj;
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                sq1 sq1Var = cv1Var.p1;
                if (sq1Var != null) {
                    sq1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return cv1Var.N6();
            default:
                ha5 ha5Var = (ha5) obj2;
                q95 q95Var = ha5Var.J1;
                q95Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ha5Var.i4 = null;
                ed2 ed2Var = (ed2) obj;
                ha5Var.T3.h(ed2Var);
                if (ha5Var.l2) {
                    ha5Var.l2 = false;
                    ha5Var.E0(true);
                    if (this.b && ed2Var != null) {
                        q95Var.y0(0);
                    }
                    ha5Var.l2 = true;
                } else {
                    ha5Var.E0(true);
                }
                ha5Var.b.requestLayout();
                return false;
        }
    }

    public ip1(cv1 cv1Var, ViewTreeObserver viewTreeObserver) {
        this.d = cv1Var;
        this.c = viewTreeObserver;
    }
}
