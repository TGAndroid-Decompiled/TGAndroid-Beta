package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class fx4 implements Runnable {
    public final byte a;
    public final jx4 b;

    public fx4(jx4 jx4Var, byte b) {
        this.a = b;
        this.b = jx4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        jx4 jx4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jx4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = jx4Var.d0) != null && valueAnimator.isRunning())) {
                    jx4Var.j(jx4Var.M);
                    return;
                } else {
                    jx4Var.n();
                    return;
                }
            default:
                jx4Var.l();
                return;
        }
    }
}
