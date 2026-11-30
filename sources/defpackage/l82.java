package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l82 extends AnimatorListenerAdapter {
    public final byte a;
    public final m82 b;

    public l82(m82 m82Var, byte b) {
        this.a = b;
        this.b = m82Var;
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
        m82 m82Var = this.b;
        switch (b) {
            case 0:
                if (m82Var.R == animator) {
                    m82Var.getSubtitleTextView().setVisibility(4);
                    m82Var.R = null;
                    return;
                }
                return;
            default:
                m82Var.R = null;
                return;
        }
    }
}
