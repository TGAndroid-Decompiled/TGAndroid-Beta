package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final rh5 b;

    public nh5(rh5 rh5Var, byte b) {
        this.a = b;
        this.b = rh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rh5 rh5Var = this.b;
        switch (b) {
            case 0:
                rh5Var.b.setVisibility(8);
                rh5Var.I = false;
                rh5Var.J = 0.0f;
                return;
            default:
                rh5Var.e.setVisibility(8);
                return;
        }
    }
}
