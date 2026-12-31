package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final pd8 b;

    public nd8(pd8 pd8Var, byte b) {
        this.a = b;
        this.b = pd8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pd8 pd8Var = this.b;
        switch (b) {
            case 0:
                pd8Var.s = null;
                return;
            default:
                pd8Var.w = null;
                return;
        }
    }
}
