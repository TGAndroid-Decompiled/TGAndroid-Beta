package defpackage;

import android.view.View;
public final class bm6 implements Runnable {
    public final lm6 a;

    public bm6(lm6 lm6Var) {
        this.a = lm6Var;
    }

    @Override
    public final void run() {
        lm6 lm6Var = this.a;
        if (lm6Var.b == null) {
            return;
        }
        for (int i = 0; i < lm6Var.b.getChildCount(); i++) {
            View childAt = lm6Var.b.getChildAt(i);
            if (childAt instanceof im6) {
                im6 im6Var = (im6) childAt;
                if (im6Var.J) {
                    im6Var.b(im6Var.n, im6Var.r);
                }
            }
        }
        hl.e3(this, 500L);
    }
}
