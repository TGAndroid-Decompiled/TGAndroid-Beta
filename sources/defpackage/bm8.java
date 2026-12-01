package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bm8 extends AnimatorListenerAdapter {
    public final byte a;
    public final im8 b;

    public bm8(im8 im8Var, byte b) {
        this.a = b;
        this.b = im8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        im8 im8Var = this.b;
        switch (b) {
            case 0:
                im8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                im8Var.S.setTranslationY(0.0f);
                return;
            default:
                im8Var.S.setTranslationY(0.0f);
                im8Var.m0();
                return;
        }
    }
}
