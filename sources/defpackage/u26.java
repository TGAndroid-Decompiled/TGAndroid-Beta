package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u26 extends AnimatorListenerAdapter {
    public final byte a;
    public final d36 b;

    public u26(d36 d36Var, byte b) {
        this.a = b;
        this.b = d36Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d36 d36Var = this.b;
        switch (b) {
            case 0:
                d36Var.d2.setTranslationY(0.0f);
                return;
            default:
                d36Var.g2 = false;
                d36Var.d2.setTranslationY(0.0f);
                d36Var.l0();
                return;
        }
    }
}
