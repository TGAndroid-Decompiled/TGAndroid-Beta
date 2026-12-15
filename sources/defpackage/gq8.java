package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gq8 extends AnimatorListenerAdapter {
    public final byte a;
    public final nq8 b;

    public gq8(nq8 nq8Var, byte b) {
        this.a = b;
        this.b = nq8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nq8 nq8Var = this.b;
        switch (b) {
            case 0:
                nq8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                nq8Var.S.setTranslationY(0.0f);
                return;
            default:
                nq8Var.S.setTranslationY(0.0f);
                nq8Var.o0();
                return;
        }
    }
}
