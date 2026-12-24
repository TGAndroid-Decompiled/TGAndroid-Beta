package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cm6 extends AnimatorListenerAdapter {
    public final byte a;
    public final cp6 b;

    public cm6(cp6 cp6Var, byte b) {
        this.a = b;
        this.b = cp6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cp6 cp6Var = this.b;
        switch (b) {
            case 0:
                if (cp6Var.d == animator) {
                    cp6Var.d = null;
                    return;
                }
                return;
            default:
                cp6Var.c.setVisibility(8);
                if (cp6Var.d == animator) {
                    cp6Var.d = null;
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
