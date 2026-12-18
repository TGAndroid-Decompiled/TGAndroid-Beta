package defpackage;

import android.animation.AnimatorSet;
public final class jt0 implements Runnable {
    public final byte a;
    public final nt0 b;
    public final AnimatorSet c;

    public jt0(nt0 nt0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = nt0Var;
        this.c = animatorSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        nt0 nt0Var = this.b;
        switch (b) {
            case 0:
                nt0Var.c.postOnAnimation(new jt0(nt0Var, animatorSet, (byte) 1));
                return;
            default:
                if (nt0Var.y == animatorSet) {
                    animatorSet.start();
                    return;
                }
                return;
        }
    }
}
