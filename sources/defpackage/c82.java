package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c82 extends AnimatorListenerAdapter {
    public final byte a;
    public final t82 b;

    public c82(t82 t82Var, byte b) {
        this.a = b;
        this.b = t82Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t82 t82Var = this.b;
        switch (b) {
            case 0:
                t82Var.Q.setTranslationY(0.0f);
                return;
            case 1:
                t82Var.Q.setTranslationY(0.0f);
                return;
            default:
                t82Var.r1 = false;
                t82Var.Q.setTranslationY(0.0f);
                t82Var.o0();
                return;
        }
    }
}
