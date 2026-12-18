package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g92 extends AnimatorListenerAdapter {
    public final byte a;
    public final y92 b;

    public g92(y92 y92Var, byte b) {
        this.a = b;
        this.b = y92Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                y92Var.T.setTranslationY(0.0f);
                return;
            case 1:
                y92Var.T.setTranslationY(0.0f);
                return;
            default:
                y92Var.u1 = false;
                y92Var.T.setTranslationY(0.0f);
                y92Var.o0();
                return;
        }
    }
}
