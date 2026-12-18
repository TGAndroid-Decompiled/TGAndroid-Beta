package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rn8 extends AnimatorListenerAdapter {
    public final byte a;
    public final tn8 b;

    public rn8(tn8 tn8Var, byte b) {
        this.a = b;
        this.b = tn8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tn8 tn8Var = this.b;
        switch (b) {
            case 0:
                tn8Var.s = null;
                return;
            default:
                tn8Var.w = null;
                return;
        }
    }
}
