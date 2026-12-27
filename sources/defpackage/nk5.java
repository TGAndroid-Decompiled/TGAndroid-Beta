package defpackage;

import android.view.ViewTreeObserver;
public final class nk5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final pl5 b;

    public nk5(pl5 pl5Var, byte b) {
        this.a = b;
        this.b = pl5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        pl5 pl5Var = this.b;
        switch (b) {
            case 0:
                pl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                pl5Var.S3.h(null);
                an.a4(pl5Var.d4);
                pl5Var.b.requestLayout();
                return false;
            default:
                pl5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                pl5Var.S3.h(null);
                an.a4(pl5Var.d4);
                pl5Var.b.requestLayout();
                return false;
        }
    }
}
