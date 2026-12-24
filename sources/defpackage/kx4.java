package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
public final class kx4 implements Runnable {
    public final byte a;
    public final ox4 b;

    public kx4(ox4 ox4Var, byte b) {
        this.a = b;
        this.b = ox4Var;
    }

    @Override
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ox4 ox4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ox4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ox4Var.d0) != null && valueAnimator.isRunning())) {
                    ox4Var.j(ox4Var.M);
                    return;
                } else {
                    ox4Var.n();
                    return;
                }
            default:
                ox4Var.l();
                return;
        }
    }
}
