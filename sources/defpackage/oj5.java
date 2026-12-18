package defpackage;

import android.view.ViewTreeObserver;
public final class oj5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final rk5 b;

    public oj5(rk5 rk5Var, byte b) {
        this.a = b;
        this.b = rk5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        rk5 rk5Var = this.b;
        switch (b) {
            case 0:
                rk5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                rk5Var.S3.h(null);
                cm.Y3(rk5Var.d4);
                rk5Var.b.requestLayout();
                return false;
            default:
                rk5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                rk5Var.S3.h(null);
                cm.Y3(rk5Var.d4);
                rk5Var.b.requestLayout();
                return false;
        }
    }
}
