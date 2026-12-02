package defpackage;

import android.view.ViewTreeObserver;
public final class bc5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final ed5 b;

    public bc5(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        ed5 ed5Var = this.b;
        switch (b) {
            case 0:
                ed5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                ed5Var.P3.h(null);
                ol.W3(ed5Var.a4);
                ed5Var.b.requestLayout();
                return false;
            default:
                ed5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                ed5Var.P3.h(null);
                ol.W3(ed5Var.a4);
                ed5Var.b.requestLayout();
                return false;
        }
    }
}
