package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v28 extends AnimatorListenerAdapter {
    public final byte a;
    public final g38 b;

    public v28(g38 g38Var, byte b) {
        this.a = b;
        this.b = g38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g38 g38Var = this.b;
        switch (b) {
            case 0:
                g38Var.H1 = 0.0f;
                g38Var.F1.setAlpha(1.0f);
                g38Var.F1.setVisibility(8);
                g38Var.F1.k();
                return;
            case 1:
                g38Var.Z1.setTranslationY(0.0f);
                return;
            default:
                g38Var.c2 = false;
                g38Var.Z1.setTranslationY(0.0f);
                g38Var.n0();
                return;
        }
    }
}
