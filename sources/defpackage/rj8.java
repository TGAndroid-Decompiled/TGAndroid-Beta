package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final yj8 b;

    public rj8(yj8 yj8Var, byte b) {
        this.a = b;
        this.b = yj8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yj8 yj8Var = this.b;
        switch (b) {
            case 0:
                yj8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                yj8Var.S.setTranslationY(0.0f);
                return;
            default:
                yj8Var.S.setTranslationY(0.0f);
                yj8Var.l0();
                return;
        }
    }
}
