package defpackage;

import android.view.ViewTreeObserver;
public final class vd5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final xe5 b;

    public vd5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        xe5 xe5Var = this.b;
        switch (b) {
            case 0:
                xe5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xe5Var.P3.h(null);
                bm.Y3(xe5Var.a4);
                xe5Var.b.requestLayout();
                return false;
            default:
                xe5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                xe5Var.P3.h(null);
                bm.Y3(xe5Var.a4);
                xe5Var.b.requestLayout();
                return false;
        }
    }
}
