package defpackage;

import android.view.ViewTreeObserver;
public final class ac5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final dd5 b;

    public ac5(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        dd5 dd5Var = this.b;
        switch (b) {
            case 0:
                dd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                dd5Var.P3.h(null);
                ol.W3(dd5Var.a4);
                dd5Var.b.requestLayout();
                return false;
            default:
                dd5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                dd5Var.P3.h(null);
                ol.W3(dd5Var.a4);
                dd5Var.b.requestLayout();
                return false;
        }
    }
}
