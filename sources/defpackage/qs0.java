package defpackage;

import android.animation.AnimatorSet;
public final class qs0 implements Runnable {
    public final byte a;
    public final us0 b;
    public final AnimatorSet c;

    public qs0(us0 us0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = us0Var;
        this.c = animatorSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        us0 us0Var = this.b;
        switch (b) {
            case 0:
                us0Var.c.postOnAnimation(new qs0(us0Var, animatorSet, (byte) 1));
                return;
            default:
                if (us0Var.y == animatorSet) {
                    animatorSet.start();
                    return;
                }
                return;
        }
    }
}
