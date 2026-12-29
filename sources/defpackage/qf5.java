package defpackage;

import android.view.ViewTreeObserver;
public final class qf5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final og5 b;

    public qf5(og5 og5Var, byte b) {
        this.a = b;
        this.b = og5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        og5 og5Var = this.b;
        switch (b) {
            case 0:
                og5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                og5Var.S3.h(null);
                nm.a4(og5Var.d4);
                og5Var.b.requestLayout();
                return false;
            default:
                og5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                og5Var.S3.h(null);
                nm.a4(og5Var.d4);
                og5Var.b.requestLayout();
                return false;
        }
    }
}
