package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class gy4 implements Runnable {
    public final byte a;
    public final ky4 b;

    public gy4(ky4 ky4Var, byte b) {
        this.a = b;
        this.b = ky4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ky4 ky4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ky4Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ky4Var.g0) != null && valueAnimator.isRunning())) {
                    ky4Var.j(ky4Var.P);
                    return;
                } else {
                    ky4Var.n();
                    return;
                }
            default:
                ky4Var.l();
                return;
        }
    }
}
