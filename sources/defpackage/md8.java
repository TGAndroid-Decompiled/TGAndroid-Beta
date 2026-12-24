package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class md8 extends AnimatorListenerAdapter {
    public final byte a;
    public final xd8 b;

    public md8(xd8 xd8Var, byte b) {
        this.a = b;
        this.b = xd8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xd8 xd8Var = this.b;
        switch (b) {
            case 0:
                xd8Var.H1 = 0.0f;
                xd8Var.F1.setAlpha(1.0f);
                xd8Var.F1.setVisibility(8);
                xd8Var.F1.k();
                return;
            case 1:
                xd8Var.Z1.setTranslationY(0.0f);
                return;
            default:
                xd8Var.c2 = false;
                xd8Var.Z1.setTranslationY(0.0f);
                xd8Var.n0();
                return;
        }
    }
}
