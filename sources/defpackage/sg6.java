package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sg6 extends AnimatorListenerAdapter {
    public final byte a;
    public final rj6 b;

    public sg6(rj6 rj6Var, byte b) {
        this.a = b;
        this.b = rj6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rj6 rj6Var = this.b;
        switch (b) {
            case 0:
                if (rj6Var.d == animator) {
                    rj6Var.d = null;
                    return;
                }
                return;
            default:
                rj6Var.c.setVisibility(8);
                if (rj6Var.d == animator) {
                    rj6Var.d = null;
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
