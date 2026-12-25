package defpackage;

import android.view.View;
public final class dx6 implements Runnable {
    public final nx6 a;

    public dx6(nx6 nx6Var) {
        this.a = nx6Var;
    }

    @Override
    public final void run() {
        nx6 nx6Var = this.a;
        if (nx6Var.b == null) {
            return;
        }
        for (int i = 0; i < nx6Var.b.getChildCount(); i++) {
            View childAt = nx6Var.b.getChildAt(i);
            if (childAt instanceof kx6) {
                kx6 kx6Var = (kx6) childAt;
                if (kx6Var.M) {
                    kx6Var.b(kx6Var.n, kx6Var.r);
                }
            }
        }
        cn.h3(this, 500L);
    }
}
