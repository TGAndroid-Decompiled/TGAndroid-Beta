package defpackage;

import android.view.ViewTreeObserver;
public final class gf5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final jg5 b;

    public gf5(jg5 jg5Var, byte b) {
        this.a = b;
        this.b = jg5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        jg5 jg5Var = this.b;
        switch (b) {
            case 0:
                jg5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                jg5Var.P3.h(null);
                bm.Z3(jg5Var.a4);
                jg5Var.b.requestLayout();
                return false;
            default:
                jg5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                jg5Var.P3.h(null);
                bm.Z3(jg5Var.a4);
                jg5Var.b.requestLayout();
                return false;
        }
    }
}
