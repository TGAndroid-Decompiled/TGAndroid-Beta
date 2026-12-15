package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f58 extends AnimatorListenerAdapter {
    public final byte a;
    public final r58 b;

    public f58(r58 r58Var, byte b) {
        this.a = b;
        this.b = r58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r58 r58Var = this.b;
        switch (b) {
            case 0:
                r58Var.C1 = 0.0f;
                r58Var.A1.setAlpha(1.0f);
                r58Var.A1.setVisibility(8);
                r58Var.A1.k();
                return;
            case 1:
                r58Var.U1.setTranslationY(0.0f);
                return;
            default:
                r58Var.X1 = false;
                r58Var.U1.setTranslationY(0.0f);
                r58Var.n0();
                return;
        }
    }
}
