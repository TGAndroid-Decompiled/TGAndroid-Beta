package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ib6 extends AnimatorListenerAdapter {
    public final byte a;
    public final rb6 b;

    public ib6(rb6 rb6Var, byte b) {
        this.a = b;
        this.b = rb6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rb6 rb6Var = this.b;
        switch (b) {
            case 0:
                rb6Var.O1.setTranslationY(0.0f);
                return;
            default:
                rb6Var.R1 = false;
                rb6Var.O1.setTranslationY(0.0f);
                rb6Var.e0();
                return;
        }
    }
}
