package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class uq6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ut6 b;

    public uq6(ut6 ut6Var, byte b) {
        this.a = b;
        this.b = ut6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                if (ut6Var.d == animator) {
                    ut6Var.d = null;
                    return;
                }
                return;
            default:
                ut6Var.c.setVisibility(8);
                if (ut6Var.d == animator) {
                    ut6Var.d = null;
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
