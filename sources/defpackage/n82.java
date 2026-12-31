package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n82 extends AnimatorListenerAdapter {
    public final byte a;
    public final o82 b;

    public n82(o82 o82Var, byte b) {
        this.a = b;
        this.b = o82Var;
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
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                if (o82Var.U == animator) {
                    o82Var.getSubtitleTextView().setVisibility(4);
                    o82Var.U = null;
                    return;
                }
                return;
            default:
                o82Var.U = null;
                return;
        }
    }
}
