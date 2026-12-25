package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ba2 extends AnimatorListenerAdapter {
    public final byte a;
    public final ta2 b;

    public ba2(ta2 ta2Var, byte b) {
        this.a = b;
        this.b = ta2Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ta2 ta2Var = this.b;
        switch (b) {
            case 0:
                ta2Var.T.setTranslationY(0.0f);
                return;
            case 1:
                ta2Var.T.setTranslationY(0.0f);
                return;
            default:
                ta2Var.u1 = false;
                ta2Var.T.setTranslationY(0.0f);
                ta2Var.o0();
                return;
        }
    }
}
