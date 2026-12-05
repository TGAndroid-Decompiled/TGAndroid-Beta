package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fj6 extends AnimatorListenerAdapter {
    public final byte a;
    public final dm6 b;

    public fj6(dm6 dm6Var, byte b) {
        this.a = b;
        this.b = dm6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dm6 dm6Var = this.b;
        switch (b) {
            case 0:
                if (dm6Var.d == animator) {
                    dm6Var.d = null;
                    return;
                }
                return;
            default:
                dm6Var.c.setVisibility(8);
                if (dm6Var.d == animator) {
                    dm6Var.d = null;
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
