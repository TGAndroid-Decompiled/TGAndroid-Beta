package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s92 extends AnimatorListenerAdapter {
    public final byte a;
    public final t92 b;

    public s92(t92 t92Var, byte b) {
        this.a = b;
        this.b = t92Var;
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
        t92 t92Var = this.b;
        switch (b) {
            case 0:
                if (t92Var.R == animator) {
                    t92Var.getSubtitleTextView().setVisibility(4);
                    t92Var.R = null;
                    return;
                }
                return;
            default:
                t92Var.R = null;
                return;
        }
    }
}
