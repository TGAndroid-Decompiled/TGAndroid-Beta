package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g82 extends AnimatorListenerAdapter {
    public final byte a;
    public final x82 b;

    public g82(x82 x82Var, byte b) {
        this.a = b;
        this.b = x82Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x82 x82Var = this.b;
        switch (b) {
            case 0:
                x82Var.Q.setTranslationY(0.0f);
                return;
            case 1:
                x82Var.Q.setTranslationY(0.0f);
                return;
            default:
                x82Var.r1 = false;
                x82Var.Q.setTranslationY(0.0f);
                x82Var.o0();
                return;
        }
    }
}
