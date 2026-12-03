package defpackage;

import android.view.View;
public final class rn6 implements Runnable {
    public final bo6 a;

    public rn6(bo6 bo6Var) {
        this.a = bo6Var;
    }

    @Override
    public final void run() {
        bo6 bo6Var = this.a;
        if (bo6Var.b == null) {
            return;
        }
        for (int i = 0; i < bo6Var.b.getChildCount(); i++) {
            View childAt = bo6Var.b.getChildAt(i);
            if (childAt instanceof yn6) {
                yn6 yn6Var = (yn6) childAt;
                if (yn6Var.J) {
                    yn6Var.b(yn6Var.n, yn6Var.r);
                }
            }
        }
        ol.e3(this, 500L);
    }
}
