package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class cx4 implements Runnable {
    public final byte a;
    public final gx4 b;

    public cx4(gx4 gx4Var, byte b) {
        this.a = b;
        this.b = gx4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        gx4 gx4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = gx4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = gx4Var.d0) != null && valueAnimator.isRunning())) {
                    gx4Var.j(gx4Var.M);
                    return;
                } else {
                    gx4Var.n();
                    return;
                }
            default:
                gx4Var.l();
                return;
        }
    }
}
