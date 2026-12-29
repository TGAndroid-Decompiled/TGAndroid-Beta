package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f78 extends AnimatorListenerAdapter {
    public final byte a;
    public final q78 b;

    public f78(q78 q78Var, byte b) {
        this.a = b;
        this.b = q78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                q78Var.H1 = 0.0f;
                q78Var.F1.setAlpha(1.0f);
                q78Var.F1.setVisibility(8);
                q78Var.F1.k();
                return;
            case 1:
                q78Var.Z1.setTranslationY(0.0f);
                return;
            default:
                q78Var.c2 = false;
                q78Var.Z1.setTranslationY(0.0f);
                q78Var.n0();
                return;
        }
    }
}
