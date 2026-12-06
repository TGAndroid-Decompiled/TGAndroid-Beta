package defpackage;

import android.view.ViewTreeObserver;
public final class qc5 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final td5 b;

    public qc5(td5 td5Var, byte b) {
        this.a = b;
        this.b = td5Var;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        td5 td5Var = this.b;
        switch (b) {
            case 0:
                td5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                td5Var.P3.h(null);
                ul.X3(td5Var.a4);
                td5Var.b.requestLayout();
                return false;
            default:
                td5Var.F1.getViewTreeObserver().removeOnPreDrawListener(this);
                td5Var.P3.h(null);
                ul.X3(td5Var.a4);
                td5Var.b.requestLayout();
                return false;
        }
    }
}
