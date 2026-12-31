package defpackage;

import android.view.ViewTreeObserver;
public final class vc5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final rd5 b;

    public vc5(rd5 rd5Var, byte b) {
        this.a = b;
        this.b = rd5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        rd5 rd5Var = this.b;
        switch (b) {
            case 0:
                rd5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                rd5Var.S3.h(null);
                pm.a4(rd5Var.d4);
                rd5Var.b.requestLayout();
                return false;
            default:
                rd5Var.I1.getViewTreeObserver().removeOnPreDrawListener(this);
                rd5Var.S3.h(null);
                pm.a4(rd5Var.d4);
                rd5Var.b.requestLayout();
                return false;
        }
    }
}
