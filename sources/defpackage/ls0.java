package defpackage;

import android.animation.AnimatorSet;
public final class ls0 implements Runnable {
    public final byte a;
    public final ps0 b;
    public final AnimatorSet c;

    public ls0(ps0 ps0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = ps0Var;
        this.c = animatorSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        ps0 ps0Var = this.b;
        switch (b) {
            case 0:
                ps0Var.c.postOnAnimation(new ls0(ps0Var, animatorSet, (byte) 1));
                return;
            default:
                if (ps0Var.y == animatorSet) {
                    animatorSet.start();
                    return;
                }
                return;
        }
    }
}
