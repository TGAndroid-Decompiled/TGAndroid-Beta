package defpackage;

import android.animation.AnimatorSet;
public final class ht0 implements Runnable {
    public final byte a;
    public final kt0 b;
    public final AnimatorSet c;

    public ht0(kt0 kt0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = kt0Var;
        this.c = animatorSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        kt0 kt0Var = this.b;
        switch (b) {
            case 0:
                kt0Var.c.postOnAnimation(new ht0(kt0Var, animatorSet, (byte) 1));
                return;
            default:
                if (kt0Var.y == animatorSet) {
                    animatorSet.start();
                    return;
                }
                return;
        }
    }
}
