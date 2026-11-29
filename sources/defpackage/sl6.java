package defpackage;

import android.view.View;
public final class sl6 implements Runnable {
    public final cm6 a;

    public sl6(cm6 cm6Var) {
        this.a = cm6Var;
    }

    @Override
    public final void run() {
        cm6 cm6Var = this.a;
        if (cm6Var.b == null) {
            return;
        }
        for (int i = 0; i < cm6Var.b.getChildCount(); i++) {
            View childAt = cm6Var.b.getChildAt(i);
            if (childAt instanceof zl6) {
                zl6 zl6Var = (zl6) childAt;
                if (zl6Var.J) {
                    zl6Var.b(zl6Var.n, zl6Var.r);
                }
            }
        }
        hm.d3(this, 500L);
    }
}
