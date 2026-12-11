package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class u78 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final m88 c;

    public u78(m88 m88Var, boolean z, byte b) {
        this.a = b;
        this.c = m88Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        m88 m88Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = m88Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    m88Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = m88Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    m88Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        m88 m88Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = m88Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        m88Var.O.setVisibility(4);
                        return;
                    } else {
                        m88Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = m88Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        m88Var.Q.setVisibility(4);
                        return;
                    } else {
                        m88Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
