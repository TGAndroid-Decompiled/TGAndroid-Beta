package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class em8 extends AnimatorListenerAdapter {
    public final byte a;
    public final lm8 b;

    public em8(lm8 lm8Var, byte b) {
        this.a = b;
        this.b = lm8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lm8 lm8Var = this.b;
        switch (b) {
            case 0:
                lm8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                lm8Var.S.setTranslationY(0.0f);
                return;
            default:
                lm8Var.S.setTranslationY(0.0f);
                lm8Var.m0();
                return;
        }
    }
}
