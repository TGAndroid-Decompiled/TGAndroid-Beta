package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g58 extends AnimatorListenerAdapter {
    public final byte a;
    public final s58 b;

    public g58(s58 s58Var, byte b) {
        this.a = b;
        this.b = s58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                s58Var.C1 = 0.0f;
                s58Var.A1.setAlpha(1.0f);
                s58Var.A1.setVisibility(8);
                s58Var.A1.k();
                return;
            case 1:
                s58Var.U1.setTranslationY(0.0f);
                return;
            default:
                s58Var.X1 = false;
                s58Var.U1.setTranslationY(0.0f);
                s58Var.n0();
                return;
        }
    }
}
