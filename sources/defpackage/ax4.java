package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class ax4 implements Runnable {
    public final byte a;
    public final ex4 b;

    public ax4(ex4 ex4Var, byte b) {
        this.a = b;
        this.b = ex4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ex4 ex4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ex4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ex4Var.d0) != null && valueAnimator.isRunning())) {
                    ex4Var.j(ex4Var.M);
                    return;
                } else {
                    ex4Var.n();
                    return;
                }
            default:
                ex4Var.l();
                return;
        }
    }
}
