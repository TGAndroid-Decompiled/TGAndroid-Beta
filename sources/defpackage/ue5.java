package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ue5 extends AnimatorListenerAdapter {
    public final byte a;
    public final vf5 b;

    public ue5(vf5 vf5Var, byte b) {
        this.a = b;
        this.b = vf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vf5 vf5Var = this.b;
        switch (b) {
            case 0:
                vf5Var.K1.setVisibility(4);
                vf5Var.L1.setVisibility(4);
                vf5Var.J1.setVisibility(4);
                return;
            default:
                vf5Var.W1 = null;
                return;
        }
    }
}
