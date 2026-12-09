package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ba2 extends AnimatorListenerAdapter {
    public final byte a;
    public final ca2 b;

    public ba2(ca2 ca2Var, byte b) {
        this.a = b;
        this.b = ca2Var;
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
        ca2 ca2Var = this.b;
        switch (b) {
            case 0:
                if (ca2Var.R == animator) {
                    ca2Var.getSubtitleTextView().setVisibility(4);
                    ca2Var.R = null;
                    return;
                }
                return;
            default:
                ca2Var.R = null;
                return;
        }
    }
}
