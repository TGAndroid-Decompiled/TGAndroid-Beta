package defpackage;

import android.animation.AnimatorSet;
public final class ju0 implements Runnable {
    public final byte a;
    public final nu0 b;
    public final AnimatorSet c;

    public ju0(nu0 nu0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = nu0Var;
        this.c = animatorSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        nu0 nu0Var = this.b;
        switch (b) {
            case 0:
                nu0Var.c.postOnAnimation(new ju0(nu0Var, animatorSet, (byte) 1));
                return;
            default:
                if (nu0Var.y == animatorSet) {
                    animatorSet.start();
                    return;
                }
                return;
        }
    }
}
