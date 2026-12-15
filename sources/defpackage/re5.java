package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class re5 extends AnimatorListenerAdapter {
    public final byte a;
    public final sf5 b;

    public re5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                sf5Var.K1.setVisibility(4);
                sf5Var.L1.setVisibility(4);
                sf5Var.J1.setVisibility(4);
                return;
            default:
                sf5Var.W1 = null;
                return;
        }
    }
}
