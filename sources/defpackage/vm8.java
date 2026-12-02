package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vm8 extends AnimatorListenerAdapter {
    public final byte a;
    public final cn8 b;

    public vm8(cn8 cn8Var, byte b) {
        this.a = b;
        this.b = cn8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cn8 cn8Var = this.b;
        switch (b) {
            case 0:
                cn8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                cn8Var.S.setTranslationY(0.0f);
                return;
            default:
                cn8Var.S.setTranslationY(0.0f);
                cn8Var.n0();
                return;
        }
    }
}
