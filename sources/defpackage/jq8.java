package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jq8 extends AnimatorListenerAdapter {
    public final byte a;
    public final qq8 b;

    public jq8(qq8 qq8Var, byte b) {
        this.a = b;
        this.b = qq8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qq8 qq8Var = this.b;
        switch (b) {
            case 0:
                qq8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                qq8Var.S.setTranslationY(0.0f);
                return;
            default:
                qq8Var.S.setTranslationY(0.0f);
                qq8Var.o0();
                return;
        }
    }
}
