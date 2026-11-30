package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class al8 extends AnimatorListenerAdapter {
    public final byte a;
    public final hl8 b;

    public al8(hl8 hl8Var, byte b) {
        this.a = b;
        this.b = hl8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hl8 hl8Var = this.b;
        switch (b) {
            case 0:
                hl8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                hl8Var.S.setTranslationY(0.0f);
                return;
            default:
                hl8Var.S.setTranslationY(0.0f);
                hl8Var.m0();
                return;
        }
    }
}
