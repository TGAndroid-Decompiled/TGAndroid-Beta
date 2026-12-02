package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q18 extends AnimatorListenerAdapter {
    public final byte a;
    public final c28 b;

    public q18(c28 c28Var, byte b) {
        this.a = b;
        this.b = c28Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c28 c28Var = this.b;
        switch (b) {
            case 0:
                c28Var.V1 = 0.0f;
                c28Var.T1.setAlpha(1.0f);
                c28Var.T1.setVisibility(8);
                c28Var.T1.k();
                return;
            case 1:
                c28Var.n2.setTranslationY(0.0f);
                return;
            default:
                c28Var.q2 = false;
                c28Var.n2.setTranslationY(0.0f);
                c28Var.v0();
                return;
        }
    }
}
