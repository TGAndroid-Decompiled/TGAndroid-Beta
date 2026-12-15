package defpackage;

import android.view.View;
public final class jq6 implements Runnable {
    public final tq6 a;

    public jq6(tq6 tq6Var) {
        this.a = tq6Var;
    }

    @Override
    public final void run() {
        tq6 tq6Var = this.a;
        if (tq6Var.b == null) {
            return;
        }
        for (int i = 0; i < tq6Var.b.getChildCount(); i++) {
            View childAt = tq6Var.b.getChildAt(i);
            if (childAt instanceof qq6) {
                qq6 qq6Var = (qq6) childAt;
                if (qq6Var.J) {
                    qq6Var.b(qq6Var.n, qq6Var.r);
                }
            }
        }
        bm.g3(this, 500L);
    }
}
