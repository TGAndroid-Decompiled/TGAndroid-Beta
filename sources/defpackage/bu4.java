package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class bu4 implements Runnable {
    public final byte a;
    public final fu4 b;

    public bu4(fu4 fu4Var, byte b) {
        this.a = b;
        this.b = fu4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        fu4 fu4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = fu4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = fu4Var.d0) != null && valueAnimator.isRunning())) {
                    fu4Var.j(fu4Var.M);
                    return;
                } else {
                    fu4Var.n();
                    return;
                }
            default:
                fu4Var.l();
                return;
        }
    }
}
