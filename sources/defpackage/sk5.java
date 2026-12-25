package defpackage;

import android.view.ViewTreeObserver;
public final class sk5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final ul5 b;

    public sk5(ul5 ul5Var, byte b) {
        this.a = b;
        this.b = ul5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        ul5 ul5Var = this.b;
        switch (b) {
            case 0:
                ul5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                ul5Var.S3.h(null);
                cn.Z3(ul5Var.d4);
                ul5Var.b.requestLayout();
                return false;
            default:
                ul5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                ul5Var.S3.h(null);
                cn.Z3(ul5Var.d4);
                ul5Var.b.requestLayout();
                return false;
        }
    }
}
