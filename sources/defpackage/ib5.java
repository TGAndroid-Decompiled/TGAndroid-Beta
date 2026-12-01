package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ib5 extends AnimatorListenerAdapter {
    public final byte a;
    public final jc5 b;

    public ib5(jc5 jc5Var, byte b) {
        this.a = b;
        this.b = jc5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jc5 jc5Var = this.b;
        switch (b) {
            case 0:
                jc5Var.K1.setVisibility(4);
                jc5Var.L1.setVisibility(4);
                jc5Var.J1.setVisibility(4);
                return;
            default:
                jc5Var.W1 = null;
                return;
        }
    }
}
