package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pl6 extends AnimatorListenerAdapter {
    public final byte a;
    public final po6 b;

    public pl6(po6 po6Var, byte b) {
        this.a = b;
        this.b = po6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                if (po6Var.d == animator) {
                    po6Var.d = null;
                    return;
                }
                return;
            default:
                po6Var.c.setVisibility(8);
                if (po6Var.d == animator) {
                    po6Var.d = null;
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
