package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nl6 extends AnimatorListenerAdapter {
    public final byte a;
    public final lo6 b;

    public nl6(lo6 lo6Var, byte b) {
        this.a = b;
        this.b = lo6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lo6 lo6Var = this.b;
        switch (b) {
            case 0:
                if (lo6Var.d == animator) {
                    lo6Var.d = null;
                    return;
                }
                return;
            default:
                lo6Var.c.setVisibility(8);
                if (lo6Var.d == animator) {
                    lo6Var.d = null;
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
