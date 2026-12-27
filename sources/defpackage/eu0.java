package defpackage;

import android.animation.AnimatorSet;
public final class eu0 implements Runnable {
    public final byte a;
    public final iu0 b;
    public final AnimatorSet c;

    public eu0(iu0 iu0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = iu0Var;
        this.c = animatorSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        iu0 iu0Var = this.b;
        switch (b) {
            case 0:
                iu0Var.c.postOnAnimation(new eu0(iu0Var, animatorSet, (byte) 1));
                return;
            default:
                if (iu0Var.y == animatorSet) {
                    animatorSet.start();
                    return;
                }
                return;
        }
    }
}
