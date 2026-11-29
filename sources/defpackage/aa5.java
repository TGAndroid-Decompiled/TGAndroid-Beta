package defpackage;

import android.view.ViewTreeObserver;
public final class aa5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final db5 b;

    public aa5(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        db5 db5Var = this.b;
        switch (b) {
            case 0:
                db5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                db5Var.T3.h(null);
                hm.V3(db5Var.e4);
                db5Var.b.requestLayout();
                return false;
            default:
                db5Var.J1.getViewTreeObserver().removeOnPreDrawListener(this);
                db5Var.T3.h(null);
                hm.V3(db5Var.e4);
                db5Var.b.requestLayout();
                return false;
        }
    }
}
