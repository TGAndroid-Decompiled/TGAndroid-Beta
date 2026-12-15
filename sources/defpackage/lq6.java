package defpackage;

import android.view.View;
public final class lq6 implements Runnable {
    public final vq6 a;

    public lq6(vq6 vq6Var) {
        this.a = vq6Var;
    }

    @Override
    public final void run() {
        vq6 vq6Var = this.a;
        if (vq6Var.b == null) {
            return;
        }
        for (int i = 0; i < vq6Var.b.getChildCount(); i++) {
            View childAt = vq6Var.b.getChildAt(i);
            if (childAt instanceof sq6) {
                sq6 sq6Var = (sq6) childAt;
                if (sq6Var.J) {
                    sq6Var.b(sq6Var.n, sq6Var.r);
                }
            }
        }
        bm.g3(this, 500L);
    }
}
