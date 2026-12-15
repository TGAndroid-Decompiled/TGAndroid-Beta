package defpackage;

import android.view.View;
public final class mq6 implements Runnable {
    public final wq6 a;

    public mq6(wq6 wq6Var) {
        this.a = wq6Var;
    }

    @Override
    public final void run() {
        wq6 wq6Var = this.a;
        if (wq6Var.b == null) {
            return;
        }
        for (int i = 0; i < wq6Var.b.getChildCount(); i++) {
            View childAt = wq6Var.b.getChildAt(i);
            if (childAt instanceof tq6) {
                tq6 tq6Var = (tq6) childAt;
                if (tq6Var.J) {
                    tq6Var.b(tq6Var.n, tq6Var.r);
                }
            }
        }
        bm.g3(this, 500L);
    }
}
