package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class um8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bn8 b;

    public um8(bn8 bn8Var, byte b) {
        this.a = b;
        this.b = bn8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bn8 bn8Var = this.b;
        switch (b) {
            case 0:
                bn8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                bn8Var.S.setTranslationY(0.0f);
                return;
            default:
                bn8Var.S.setTranslationY(0.0f);
                bn8Var.n0();
                return;
        }
    }
}
