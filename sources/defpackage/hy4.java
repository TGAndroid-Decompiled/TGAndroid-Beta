package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class hy4 implements Runnable {
    public final byte a;
    public final ly4 b;

    public hy4(ly4 ly4Var, byte b) {
        this.a = b;
        this.b = ly4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ly4 ly4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ly4Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ly4Var.g0) != null && valueAnimator.isRunning())) {
                    ly4Var.j(ly4Var.P);
                    return;
                } else {
                    ly4Var.n();
                    return;
                }
            default:
                ly4Var.l();
                return;
        }
    }
}
