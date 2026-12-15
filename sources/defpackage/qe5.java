package defpackage;

import android.view.ViewTreeObserver;
public final class qe5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final sf5 b;

    public qe5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                sf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                sf5Var.P3.h(null);
                bm.Y3(sf5Var.a4);
                sf5Var.b.requestLayout();
                return false;
            default:
                sf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                sf5Var.P3.h(null);
                bm.Y3(sf5Var.a4);
                sf5Var.b.requestLayout();
                return false;
        }
    }
}
