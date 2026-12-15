package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ml6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ko6 b;

    public ml6(ko6 ko6Var, byte b) {
        this.a = b;
        this.b = ko6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                if (ko6Var.d == animator) {
                    ko6Var.d = null;
                    return;
                }
                return;
            default:
                ko6Var.c.setVisibility(8);
                if (ko6Var.d == animator) {
                    ko6Var.d = null;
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
