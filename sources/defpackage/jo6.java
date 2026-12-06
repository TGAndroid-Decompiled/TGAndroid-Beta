package defpackage;

import android.view.View;
public final class jo6 implements Runnable {
    public final to6 a;

    public jo6(to6 to6Var) {
        this.a = to6Var;
    }

    @Override
    public final void run() {
        to6 to6Var = this.a;
        if (to6Var.b == null) {
            return;
        }
        for (int i = 0; i < to6Var.b.getChildCount(); i++) {
            View childAt = to6Var.b.getChildAt(i);
            if (childAt instanceof qo6) {
                qo6 qo6Var = (qo6) childAt;
                if (qo6Var.J) {
                    qo6Var.b(qo6Var.n, qo6Var.r);
                }
            }
        }
        ul.f3(this, 500L);
    }
}
