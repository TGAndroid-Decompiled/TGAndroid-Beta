package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mq8 extends AnimatorListenerAdapter {
    public final byte a;
    public final tq8 b;

    public mq8(tq8 tq8Var, byte b) {
        this.a = b;
        this.b = tq8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tq8 tq8Var = this.b;
        switch (b) {
            case 0:
                tq8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                tq8Var.S.setTranslationY(0.0f);
                return;
            default:
                tq8Var.S.setTranslationY(0.0f);
                tq8Var.o0();
                return;
        }
    }
}
