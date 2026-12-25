package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bc2 extends AnimatorListenerAdapter {
    public final byte a;
    public final cc2 b;

    public bc2(cc2 cc2Var, byte b) {
        this.a = b;
        this.b = cc2Var;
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
        cc2 cc2Var = this.b;
        switch (b) {
            case 0:
                if (cc2Var.U == animator) {
                    cc2Var.getSubtitleTextView().setVisibility(4);
                    cc2Var.U = null;
                    return;
                }
                return;
            default:
                cc2Var.U = null;
                return;
        }
    }
}
