package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pj5 extends AnimatorListenerAdapter {
    public final byte a;
    public final rk5 b;

    public pj5(rk5 rk5Var, byte b) {
        this.a = b;
        this.b = rk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rk5 rk5Var = this.b;
        switch (b) {
            case 0:
                rk5Var.N1.setVisibility(4);
                rk5Var.O1.setVisibility(4);
                rk5Var.M1.setVisibility(4);
                return;
            default:
                rk5Var.Z1 = null;
                return;
        }
    }
}
