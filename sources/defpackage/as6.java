package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class as6 extends AnimatorListenerAdapter {
    public final byte a;
    public final bv6 b;

    public as6(bv6 bv6Var, byte b) {
        this.a = b;
        this.b = bv6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bv6 bv6Var = this.b;
        switch (b) {
            case 0:
                if (bv6Var.d == animator) {
                    bv6Var.d = null;
                    return;
                }
                return;
            default:
                bv6Var.c.setVisibility(8);
                if (bv6Var.d == animator) {
                    bv6Var.d = null;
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
