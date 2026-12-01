package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f92 extends AnimatorListenerAdapter {
    public final byte a;
    public final g92 b;

    public f92(g92 g92Var, byte b) {
        this.a = b;
        this.b = g92Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.R = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g92 g92Var = this.b;
        switch (b) {
            case 0:
                if (g92Var.R == animator) {
                    g92Var.getSubtitleTextView().setVisibility(4);
                    g92Var.R = null;
                    return;
                }
                return;
            default:
                g92Var.R = null;
                return;
        }
    }
}
