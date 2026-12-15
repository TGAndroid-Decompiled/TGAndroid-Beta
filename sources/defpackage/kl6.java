package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kl6 extends AnimatorListenerAdapter {
    public final byte a;
    public final io6 b;

    public kl6(io6 io6Var, byte b) {
        this.a = b;
        this.b = io6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        io6 io6Var = this.b;
        switch (b) {
            case 0:
                if (io6Var.d == animator) {
                    io6Var.d = null;
                    return;
                }
                return;
            default:
                io6Var.c.setVisibility(8);
                if (io6Var.d == animator) {
                    io6Var.d = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.c.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
