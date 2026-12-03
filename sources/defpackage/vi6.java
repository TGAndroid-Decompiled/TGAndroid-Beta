package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vi6 extends AnimatorListenerAdapter {
    public final byte a;
    public final tl6 b;

    public vi6(tl6 tl6Var, byte b) {
        this.a = b;
        this.b = tl6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                if (tl6Var.d == animator) {
                    tl6Var.d = null;
                    return;
                }
                return;
            default:
                tl6Var.c.setVisibility(8);
                if (tl6Var.d == animator) {
                    tl6Var.d = null;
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
