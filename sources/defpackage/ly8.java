package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ly8 extends AnimatorListenerAdapter {
    public final byte a;
    public final sy8 b;

    public ly8(sy8 sy8Var, byte b) {
        this.a = b;
        this.b = sy8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sy8 sy8Var = this.b;
        switch (b) {
            case 0:
                sy8Var.V.setTranslationY(0.0f);
                return;
            case 1:
                sy8Var.V.setTranslationY(0.0f);
                return;
            default:
                sy8Var.V.setTranslationY(0.0f);
                sy8Var.v0();
                return;
        }
    }
}
