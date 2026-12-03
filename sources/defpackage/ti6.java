package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ti6 extends AnimatorListenerAdapter {
    public final byte a;
    public final rl6 b;

    public ti6(rl6 rl6Var, byte b) {
        this.a = b;
        this.b = rl6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                if (rl6Var.d == animator) {
                    rl6Var.d = null;
                    return;
                }
                return;
            default:
                rl6Var.c.setVisibility(8);
                if (rl6Var.d == animator) {
                    rl6Var.d = null;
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
