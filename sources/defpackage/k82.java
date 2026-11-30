package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k82 extends AnimatorListenerAdapter {
    public final byte a;
    public final l82 b;

    public k82(l82 l82Var, byte b) {
        this.a = b;
        this.b = l82Var;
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
        l82 l82Var = this.b;
        switch (b) {
            case 0:
                if (l82Var.R == animator) {
                    l82Var.getSubtitleTextView().setVisibility(4);
                    l82Var.R = null;
                    return;
                }
                return;
            default:
                l82Var.R = null;
                return;
        }
    }
}
