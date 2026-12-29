package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u92 extends AnimatorListenerAdapter {
    public final byte a;
    public final v92 b;

    public u92(v92 v92Var, byte b) {
        this.a = b;
        this.b = v92Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.U = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v92 v92Var = this.b;
        switch (b) {
            case 0:
                if (v92Var.U == animator) {
                    v92Var.getSubtitleTextView().setVisibility(4);
                    v92Var.U = null;
                    return;
                }
                return;
            default:
                v92Var.U = null;
                return;
        }
    }
}
