package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final jg5 b;

    public hf5(jg5 jg5Var, byte b) {
        this.a = b;
        this.b = jg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jg5 jg5Var = this.b;
        switch (b) {
            case 0:
                jg5Var.K1.setVisibility(4);
                jg5Var.L1.setVisibility(4);
                jg5Var.J1.setVisibility(4);
                return;
            default:
                jg5Var.W1 = null;
                return;
        }
    }
}
