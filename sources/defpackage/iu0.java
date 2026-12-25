package defpackage;

import android.animation.AnimatorSet;
public final class iu0 implements Runnable {
    public final byte a;
    public final mu0 b;
    public final AnimatorSet c;

    public iu0(mu0 mu0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = mu0Var;
        this.c = animatorSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        mu0 mu0Var = this.b;
        switch (b) {
            case 0:
                mu0Var.c.postOnAnimation(new iu0(mu0Var, animatorSet, (byte) 1));
                return;
            default:
                if (mu0Var.y == animatorSet) {
                    animatorSet.start();
                    return;
                }
                return;
        }
    }
}
