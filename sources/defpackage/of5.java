package defpackage;

import android.view.ViewTreeObserver;
public final class of5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final mg5 b;

    public of5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                mg5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                mg5Var.S3.h(null);
                nm.a4(mg5Var.d4);
                mg5Var.b.requestLayout();
                return false;
            default:
                mg5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                mg5Var.S3.h(null);
                nm.a4(mg5Var.d4);
                mg5Var.b.requestLayout();
                return false;
        }
    }
}
