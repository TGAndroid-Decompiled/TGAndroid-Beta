package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class g25 implements Runnable {
    public final byte a;
    public final k25 b;

    public g25(k25 k25Var, byte b) {
        this.a = b;
        this.b = k25Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        k25 k25Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = k25Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = k25Var.g0) != null && valueAnimator.isRunning())) {
                    k25Var.j(k25Var.P);
                    return;
                } else {
                    k25Var.n();
                    return;
                }
            default:
                k25Var.l();
                return;
        }
    }
}
