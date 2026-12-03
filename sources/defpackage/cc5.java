package defpackage;

import android.view.ViewTreeObserver;
public final class cc5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final fd5 b;

    public cc5(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                fd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                fd5Var.P3.h(null);
                pl.X3(fd5Var.a4);
                fd5Var.b.requestLayout();
                return false;
            default:
                fd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                fd5Var.P3.h(null);
                pl.X3(fd5Var.a4);
                fd5Var.b.requestLayout();
                return false;
        }
    }
}
