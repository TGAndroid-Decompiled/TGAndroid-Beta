package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mc8 extends AnimatorListenerAdapter {
    public final byte a;
    public final xc8 b;

    public mc8(xc8 xc8Var, byte b) {
        this.a = b;
        this.b = xc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                xc8Var.H1 = 0.0f;
                xc8Var.F1.setAlpha(1.0f);
                xc8Var.F1.setVisibility(8);
                xc8Var.F1.k();
                return;
            case 1:
                xc8Var.Z1.setTranslationY(0.0f);
                return;
            default:
                xc8Var.c2 = false;
                xc8Var.Z1.setTranslationY(0.0f);
                xc8Var.n0();
                return;
        }
    }
}
