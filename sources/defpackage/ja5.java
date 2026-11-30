package defpackage;

import android.view.ViewTreeObserver;
public final class ja5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final lb5 b;

    public ja5(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        lb5 lb5Var = this.b;
        switch (b) {
            case 0:
                lb5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                lb5Var.T3.h(null);
                hl.W3(lb5Var.e4);
                lb5Var.b.requestLayout();
                return false;
            default:
                lb5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                lb5Var.T3.h(null);
                hl.W3(lb5Var.e4);
                lb5Var.b.requestLayout();
                return false;
        }
    }
}
