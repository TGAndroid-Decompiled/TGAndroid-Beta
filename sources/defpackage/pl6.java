package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pl6 extends AnimatorListenerAdapter {
    public final byte a;
    public final no6 b;

    public pl6(no6 no6Var, byte b) {
        this.a = b;
        this.b = no6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                if (no6Var.d == animator) {
                    no6Var.d = null;
                    return;
                }
                return;
            default:
                no6Var.c.setVisibility(8);
                if (no6Var.d == animator) {
                    no6Var.d = null;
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
