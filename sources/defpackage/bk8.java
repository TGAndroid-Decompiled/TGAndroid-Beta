package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bk8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ik8 b;

    public bk8(ik8 ik8Var, byte b) {
        this.a = b;
        this.b = ik8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ik8 ik8Var = this.b;
        switch (b) {
            case 0:
                ik8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                ik8Var.S.setTranslationY(0.0f);
                return;
            default:
                ik8Var.S.setTranslationY(0.0f);
                ik8Var.n0();
                return;
        }
    }
}
