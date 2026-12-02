package defpackage;

import android.animation.AnimatorSet;
public final class ks0 implements Runnable {
    public final byte a;
    public final os0 b;
    public final AnimatorSet c;

    public ks0(os0 os0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = os0Var;
        this.c = animatorSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        os0 os0Var = this.b;
        switch (b) {
            case 0:
                os0Var.c.postOnAnimation(new ks0(os0Var, animatorSet, (byte) 1));
                return;
            default:
                if (os0Var.y == animatorSet) {
                    animatorSet.start();
                    return;
                }
                return;
        }
    }
}
