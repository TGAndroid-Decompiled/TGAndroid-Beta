package defpackage;

import android.view.ViewTreeObserver;
public final class kc5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final nd5 b;

    public kc5(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        nd5 nd5Var = this.b;
        switch (b) {
            case 0:
                nd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                nd5Var.P3.h(null);
                pl.X3(nd5Var.a4);
                nd5Var.b.requestLayout();
                return false;
            default:
                nd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                nd5Var.P3.h(null);
                pl.X3(nd5Var.a4);
                nd5Var.b.requestLayout();
                return false;
        }
    }
}
