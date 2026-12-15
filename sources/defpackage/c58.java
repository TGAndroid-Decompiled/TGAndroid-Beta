package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c58 extends AnimatorListenerAdapter {
    public final byte a;
    public final o58 b;

    public c58(o58 o58Var, byte b) {
        this.a = b;
        this.b = o58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                o58Var.C1 = 0.0f;
                o58Var.A1.setAlpha(1.0f);
                o58Var.A1.setVisibility(8);
                o58Var.A1.k();
                return;
            case 1:
                o58Var.U1.setTranslationY(0.0f);
                return;
            default:
                o58Var.X1 = false;
                o58Var.U1.setTranslationY(0.0f);
                o58Var.n0();
                return;
        }
    }
}
