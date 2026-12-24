package defpackage;

import android.animation.AnimatorSet;
public final class rs0 implements Runnable {
    public final byte a;
    public final vs0 b;
    public final AnimatorSet c;

    public rs0(vs0 vs0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = vs0Var;
        this.c = animatorSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        vs0 vs0Var = this.b;
        switch (b) {
            case 0:
                vs0Var.c.postOnAnimation(new rs0(vs0Var, animatorSet, (byte) 1));
                return;
            default:
                if (vs0Var.y == animatorSet) {
                    animatorSet.start();
                    return;
                }
                return;
        }
    }
}
