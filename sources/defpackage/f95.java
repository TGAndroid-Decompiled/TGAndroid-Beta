package defpackage;

import android.view.ViewTreeObserver;
public final class f95 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final ha5 b;

    public f95(ha5 ha5Var, byte b) {
        this.a = b;
        this.b = ha5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        ha5 ha5Var = this.b;
        switch (b) {
            case 0:
                ha5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                ha5Var.T3.h(null);
                gl.W3(ha5Var.e4);
                ha5Var.b.requestLayout();
                return false;
            default:
                ha5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                ha5Var.T3.h(null);
                gl.W3(ha5Var.e4);
                ha5Var.b.requestLayout();
                return false;
        }
    }
}
