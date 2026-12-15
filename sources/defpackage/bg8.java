package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final eg8 b;

    public bg8(eg8 eg8Var, byte b) {
        this.a = b;
        this.b = eg8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        eg8 eg8Var = this.b;
        switch (b) {
            case 0:
                eg8Var.s1 = null;
                return;
            default:
                eg8Var.t1 = null;
                return;
        }
    }
}
