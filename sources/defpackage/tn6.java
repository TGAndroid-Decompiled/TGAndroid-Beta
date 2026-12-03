package defpackage;

import android.view.View;
public final class tn6 implements Runnable {
    public final do6 a;

    public tn6(do6 do6Var) {
        this.a = do6Var;
    }

    @Override
    public final void run() {
        do6 do6Var = this.a;
        if (do6Var.b == null) {
            return;
        }
        for (int i = 0; i < do6Var.b.getChildCount(); i++) {
            View childAt = do6Var.b.getChildAt(i);
            if (childAt instanceof ao6) {
                ao6 ao6Var = (ao6) childAt;
                if (ao6Var.J) {
                    ao6Var.b(ao6Var.n, ao6Var.r);
                }
            }
        }
        pl.f3(this, 500L);
    }
}
