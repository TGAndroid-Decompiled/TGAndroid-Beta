package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class pw4 implements Runnable {
    public final byte a;
    public final tw4 b;

    public pw4(tw4 tw4Var, byte b) {
        this.a = b;
        this.b = tw4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        tw4 tw4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = tw4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = tw4Var.d0) != null && valueAnimator.isRunning())) {
                    tw4Var.j(tw4Var.M);
                    return;
                } else {
                    tw4Var.n();
                    return;
                }
            default:
                tw4Var.l();
                return;
        }
    }
}
