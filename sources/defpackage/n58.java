package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n58 extends AnimatorListenerAdapter {
    public final byte a;
    public final y58 b;

    public n58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.H1 = 0.0f;
                y58Var.F1.setAlpha(1.0f);
                y58Var.F1.setVisibility(8);
                y58Var.F1.k();
                return;
            case 1:
                y58Var.Z1.setTranslationY(0.0f);
                return;
            default:
                y58Var.c2 = false;
                y58Var.Z1.setTranslationY(0.0f);
                y58Var.n0();
                return;
        }
    }
}
