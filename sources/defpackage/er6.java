package defpackage;

import android.view.View;
public final class er6 implements Runnable {
    public final or6 a;

    public er6(or6 or6Var) {
        this.a = or6Var;
    }

    @Override
    public final void run() {
        or6 or6Var = this.a;
        if (or6Var.b == null) {
            return;
        }
        for (int i = 0; i < or6Var.b.getChildCount(); i++) {
            View childAt = or6Var.b.getChildAt(i);
            if (childAt instanceof lr6) {
                lr6 lr6Var = (lr6) childAt;
                if (lr6Var.J) {
                    lr6Var.b(lr6Var.n, lr6Var.r);
                }
            }
        }
        bm.h3(this, 500L);
    }
}
