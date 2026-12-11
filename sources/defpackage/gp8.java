package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gp8 extends AnimatorListenerAdapter {
    public final byte a;
    public final np8 b;

    public gp8(np8 np8Var, byte b) {
        this.a = b;
        this.b = np8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        np8 np8Var = this.b;
        switch (b) {
            case 0:
                np8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                np8Var.S.setTranslationY(0.0f);
                return;
            default:
                np8Var.S.setTranslationY(0.0f);
                np8Var.o0();
                return;
        }
    }
}
