package defpackage;

import android.animation.AnimatorSet;
public final class vs0 implements Runnable {
    public final byte a;
    public final zs0 b;
    public final AnimatorSet c;

    public vs0(zs0 zs0Var, AnimatorSet animatorSet, byte b) {
        this.a = b;
        this.b = zs0Var;
        this.c = animatorSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        AnimatorSet animatorSet = this.c;
        zs0 zs0Var = this.b;
        switch (b) {
            case 0:
                zs0Var.c.postOnAnimation(new vs0(zs0Var, animatorSet, (byte) 1));
                return;
            default:
                if (zs0Var.y == animatorSet) {
                    animatorSet.start();
                    return;
                }
                return;
        }
    }
}
