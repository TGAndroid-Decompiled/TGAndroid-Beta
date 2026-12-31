package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tc8 extends AnimatorListenerAdapter {
    public final byte a;
    public final vc8 b;

    public tc8(vc8 vc8Var, byte b) {
        this.a = b;
        this.b = vc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vc8 vc8Var = this.b;
        switch (b) {
            case 0:
                vc8Var.v1 = null;
                return;
            default:
                vc8Var.w1 = null;
                return;
        }
    }
}
