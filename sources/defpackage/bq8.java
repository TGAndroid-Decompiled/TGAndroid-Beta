package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bq8 extends AnimatorListenerAdapter {
    public final byte a;
    public final iq8 b;

    public bq8(iq8 iq8Var, byte b) {
        this.a = b;
        this.b = iq8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        iq8 iq8Var = this.b;
        switch (b) {
            case 0:
                iq8Var.V.setTranslationY(0.0f);
                return;
            case 1:
                iq8Var.V.setTranslationY(0.0f);
                return;
            default:
                iq8Var.V.setTranslationY(0.0f);
                iq8Var.v0();
                return;
        }
    }
}
