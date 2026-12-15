package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class te5 extends AnimatorListenerAdapter {
    public final byte a;
    public final uf5 b;

    public te5(uf5 uf5Var, byte b) {
        this.a = b;
        this.b = uf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uf5 uf5Var = this.b;
        switch (b) {
            case 0:
                uf5Var.K1.setVisibility(4);
                uf5Var.L1.setVisibility(4);
                uf5Var.J1.setVisibility(4);
                return;
            default:
                uf5Var.W1 = null;
                return;
        }
    }
}
