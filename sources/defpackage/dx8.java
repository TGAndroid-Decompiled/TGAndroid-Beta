package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dx8 extends AnimatorListenerAdapter {
    public final byte a;
    public final kx8 b;

    public dx8(kx8 kx8Var, byte b) {
        this.a = b;
        this.b = kx8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kx8 kx8Var = this.b;
        switch (b) {
            case 0:
                kx8Var.V.setTranslationY(0.0f);
                return;
            case 1:
                kx8Var.V.setTranslationY(0.0f);
                return;
            default:
                kx8Var.V.setTranslationY(0.0f);
                kx8Var.u0();
                return;
        }
    }
}
