package defpackage;

import android.view.ViewTreeObserver;
public final class ve5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final xf5 b;

    public ve5(xf5 xf5Var, byte b) {
        this.a = b;
        this.b = xf5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        xf5 xf5Var = this.b;
        switch (b) {
            case 0:
                xf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xf5Var.P3.h(null);
                bm.Y3(xf5Var.a4);
                xf5Var.b.requestLayout();
                return false;
            default:
                xf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xf5Var.P3.h(null);
                bm.Y3(xf5Var.a4);
                xf5Var.b.requestLayout();
                return false;
        }
    }
}
