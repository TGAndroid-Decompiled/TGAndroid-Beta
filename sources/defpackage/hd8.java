package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final sd8 b;

    public hd8(sd8 sd8Var, byte b) {
        this.a = b;
        this.b = sd8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                sd8Var.H1 = 0.0f;
                sd8Var.F1.setAlpha(1.0f);
                sd8Var.F1.setVisibility(8);
                sd8Var.F1.k();
                return;
            case 1:
                sd8Var.Z1.setTranslationY(0.0f);
                return;
            default:
                sd8Var.c2 = false;
                sd8Var.Z1.setTranslationY(0.0f);
                sd8Var.n0();
                return;
        }
    }
}
