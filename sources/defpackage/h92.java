package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h92 extends AnimatorListenerAdapter {
    public final byte a;
    public final i92 b;

    public h92(i92 i92Var, byte b) {
        this.a = b;
        this.b = i92Var;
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
        i92 i92Var = this.b;
        switch (b) {
            case 0:
                if (i92Var.R == animator) {
                    i92Var.getSubtitleTextView().setVisibility(4);
                    i92Var.R = null;
                    return;
                }
                return;
            default:
                i92Var.R = null;
                return;
        }
    }
}
