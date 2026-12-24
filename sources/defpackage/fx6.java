package defpackage;

import android.view.View;
public final class fx6 implements Runnable {
    public final qx6 a;

    public fx6(qx6 qx6Var) {
        this.a = qx6Var;
    }

    @Override
    public final void run() {
        qx6 qx6Var = this.a;
        if (qx6Var.b == null) {
            return;
        }
        for (int i = 0; i < qx6Var.b.getChildCount(); i++) {
            View childAt = qx6Var.b.getChildAt(i);
            if (childAt instanceof nx6) {
                nx6 nx6Var = (nx6) childAt;
                if (nx6Var.M) {
                    nx6Var.b(nx6Var.n, nx6Var.r);
                }
            }
        }
        cn.h3(this, 500L);
    }
}
