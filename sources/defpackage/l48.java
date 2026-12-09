package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l48 extends AnimatorListenerAdapter {
    public final byte a;
    public final y48 b;

    public l48(y48 y48Var, byte b) {
        this.a = b;
        this.b = y48Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y48 y48Var = this.b;
        switch (b) {
            case 0:
                y48Var.B1 = 0.0f;
                y48Var.z1.setAlpha(1.0f);
                y48Var.z1.setVisibility(8);
                y48Var.z1.k();
                return;
            case 1:
                y48Var.T1.setTranslationY(0.0f);
                return;
            default:
                y48Var.W1 = false;
                y48Var.T1.setTranslationY(0.0f);
                y48Var.n0();
                return;
        }
    }
}
