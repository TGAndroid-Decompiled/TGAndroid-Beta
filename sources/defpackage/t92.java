package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t92 extends AnimatorListenerAdapter {
    public final byte a;
    public final u92 b;

    public t92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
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
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                if (u92Var.R == animator) {
                    u92Var.getSubtitleTextView().setVisibility(4);
                    u92Var.R = null;
                    return;
                }
                return;
            default:
                u92Var.R = null;
                return;
        }
    }
}
