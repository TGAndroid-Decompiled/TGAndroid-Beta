package defpackage;

import android.view.View;
public final class do6 implements Runnable {
    public final no6 a;

    public do6(no6 no6Var) {
        this.a = no6Var;
    }

    @Override
    public final void run() {
        no6 no6Var = this.a;
        if (no6Var.b == null) {
            return;
        }
        for (int i = 0; i < no6Var.b.getChildCount(); i++) {
            View childAt = no6Var.b.getChildAt(i);
            if (childAt instanceof ko6) {
                ko6 ko6Var = (ko6) childAt;
                if (ko6Var.J) {
                    ko6Var.b(ko6Var.n, ko6Var.r);
                }
            }
        }
        pl.f3(this, 500L);
    }
}
