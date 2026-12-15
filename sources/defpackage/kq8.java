package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kq8 extends AnimatorListenerAdapter {
    public final byte a;
    public final rq8 b;

    public kq8(rq8 rq8Var, byte b) {
        this.a = b;
        this.b = rq8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rq8 rq8Var = this.b;
        switch (b) {
            case 0:
                rq8Var.S.setTranslationY(0.0f);
                return;
            case 1:
                rq8Var.S.setTranslationY(0.0f);
                return;
            default:
                rq8Var.S.setTranslationY(0.0f);
                rq8Var.o0();
                return;
        }
    }
}
