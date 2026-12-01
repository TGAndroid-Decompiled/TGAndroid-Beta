package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ai6 extends AnimatorListenerAdapter {
    public final byte a;
    public final yk6 b;

    public ai6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                if (yk6Var.d == animator) {
                    yk6Var.d = null;
                    return;
                }
                return;
            default:
                yk6Var.c.setVisibility(8);
                if (yk6Var.d == animator) {
                    yk6Var.d = null;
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
