package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kj6 extends AnimatorListenerAdapter {
    public final byte a;
    public final im6 b;

    public kj6(im6 im6Var, byte b) {
        this.a = b;
        this.b = im6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        im6 im6Var = this.b;
        switch (b) {
            case 0:
                if (im6Var.d == animator) {
                    im6Var.d = null;
                    return;
                }
                return;
            default:
                im6Var.c.setVisibility(8);
                if (im6Var.d == animator) {
                    im6Var.d = null;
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
