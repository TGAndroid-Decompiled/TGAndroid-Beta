package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final nd5 b;

    public lc5(nd5 nd5Var, byte b) {
        this.a = b;
        this.b = nd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nd5 nd5Var = this.b;
        switch (b) {
            case 0:
                nd5Var.K1.setVisibility(4);
                nd5Var.L1.setVisibility(4);
                nd5Var.J1.setVisibility(4);
                return;
            default:
                nd5Var.W1 = null;
                return;
        }
    }
}
