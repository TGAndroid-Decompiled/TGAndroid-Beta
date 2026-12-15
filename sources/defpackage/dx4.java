package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class dx4 implements Runnable {
    public final byte a;
    public final hx4 b;

    public dx4(hx4 hx4Var, byte b) {
        this.a = b;
        this.b = hx4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        hx4 hx4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = hx4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = hx4Var.d0) != null && valueAnimator.isRunning())) {
                    hx4Var.j(hx4Var.M);
                    return;
                } else {
                    hx4Var.n();
                    return;
                }
            default:
                hx4Var.l();
                return;
        }
    }
}
