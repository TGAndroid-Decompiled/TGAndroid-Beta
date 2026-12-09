package defpackage;

import android.view.View;
public final class qp6 implements Runnable {
    public final aq6 a;

    public qp6(aq6 aq6Var) {
        this.a = aq6Var;
    }

    @Override
    public final void run() {
        aq6 aq6Var = this.a;
        if (aq6Var.b == null) {
            return;
        }
        for (int i = 0; i < aq6Var.b.getChildCount(); i++) {
            View childAt = aq6Var.b.getChildAt(i);
            if (childAt instanceof xp6) {
                xp6 xp6Var = (xp6) childAt;
                if (xp6Var.J) {
                    xp6Var.b(xp6Var.n, xp6Var.r);
                }
            }
        }
        bm.g3(this, 500L);
    }
}
