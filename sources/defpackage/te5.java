package defpackage;

import android.view.ViewTreeObserver;
public final class te5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final vf5 b;

    public te5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        vf5 vf5Var = this.b;
        switch (b) {
            case 0:
                vf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                vf5Var.P3.h(null);
                bm.Y3(vf5Var.a4);
                vf5Var.b.requestLayout();
                return false;
            default:
                vf5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                vf5Var.P3.h(null);
                bm.Y3(vf5Var.a4);
                vf5Var.b.requestLayout();
                return false;
        }
    }
}
