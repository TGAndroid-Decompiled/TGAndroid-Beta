package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pz5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yz5 b;

    public pz5(yz5 yz5Var, byte b) {
        this.a = b;
        this.b = yz5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yz5 yz5Var = this.b;
        switch (b) {
            case 0:
                yz5Var.T1.setTranslationY(0.0f);
                return;
            default:
                yz5Var.W1 = false;
                yz5Var.T1.setTranslationY(0.0f);
                yz5Var.j0();
                return;
        }
    }
}
