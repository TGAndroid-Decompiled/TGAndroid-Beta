package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q62 extends AnimatorListenerAdapter {
    public final byte a;
    public final h72 b;

    public q62(h72 h72Var, byte b) {
        this.a = b;
        this.b = h72Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h72 h72Var = this.b;
        switch (b) {
            case 0:
                h72Var.F.setTranslationY(0.0f);
                return;
            case 1:
                h72Var.F.setTranslationY(0.0f);
                return;
            default:
                h72Var.g1 = false;
                h72Var.F.setTranslationY(0.0f);
                h72Var.a0();
                return;
        }
    }
}
