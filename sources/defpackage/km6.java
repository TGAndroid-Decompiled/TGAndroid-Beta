package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class km6 extends AnimatorListenerAdapter {
    public final byte a;
    public final kp6 b;

    public km6(kp6 kp6Var, byte b) {
        this.a = b;
        this.b = kp6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kp6 kp6Var = this.b;
        switch (b) {
            case 0:
                if (kp6Var.d == animator) {
                    kp6Var.d = null;
                    return;
                }
                return;
            default:
                kp6Var.c.setVisibility(8);
                if (kp6Var.d == animator) {
                    kp6Var.d = null;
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
