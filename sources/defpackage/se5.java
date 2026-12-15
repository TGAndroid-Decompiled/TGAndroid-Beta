package defpackage;

import android.view.ViewTreeObserver;
public final class se5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final uf5 b;

    public se5(uf5 uf5Var, byte b) {
        this.a = b;
        this.b = uf5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        uf5 uf5Var = this.b;
        switch (b) {
            case 0:
                uf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                uf5Var.P3.h(null);
                bm.Y3(uf5Var.a4);
                uf5Var.b.requestLayout();
                return false;
            default:
                uf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                uf5Var.P3.h(null);
                bm.Y3(uf5Var.a4);
                uf5Var.b.requestLayout();
                return false;
        }
    }
}
