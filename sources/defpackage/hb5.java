package defpackage;

import android.view.ViewTreeObserver;
public final class hb5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final jc5 b;

    public hb5(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        jc5 jc5Var = this.b;
        switch (b) {
            case 0:
                jc5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                jc5Var.P3.h(null);
                gl.W3(jc5Var.a4);
                jc5Var.b.requestLayout();
                return false;
            default:
                jc5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                jc5Var.P3.h(null);
                gl.W3(jc5Var.a4);
                jc5Var.b.requestLayout();
                return false;
        }
    }
}
