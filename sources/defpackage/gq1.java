package defpackage;

import android.view.ViewTreeObserver;
public final class gq1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a = 1;
    public boolean b;
    public final Object c;
    public final Object d;

    public gq1(db5 db5Var, ce2 ce2Var, boolean z) {
        this.d = db5Var;
        this.c = ce2Var;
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
                qr1 qr1Var = zv1Var.p1;
                if (qr1Var != null) {
                    qr1Var.getViewTreeObserver().removeOnPreDrawListener(this);
                }
                if (this.b) {
                    return true;
                }
                this.b = true;
                return zv1Var.O6();
            default:
                db5 db5Var = (db5) obj2;
                la5 la5Var = db5Var.J1;
                la5Var.getViewTreeObserver().removeOnPreDrawListener(this);
                db5Var.i4 = null;
                ce2 ce2Var = (ce2) obj;
                db5Var.T3.h(ce2Var);
                if (db5Var.l2) {
                    db5Var.l2 = false;
                    db5Var.E0(true);
                    if (this.b && ce2Var != null) {
                        la5Var.x0(0);
                    }
                    db5Var.l2 = true;
                } else {
                    db5Var.E0(true);
                }
                db5Var.b.requestLayout();
                return false;
        }
    }

    public gq1(zv1 zv1Var, ViewTreeObserver viewTreeObserver) {
        this.d = zv1Var;
        this.c = viewTreeObserver;
    }
}
