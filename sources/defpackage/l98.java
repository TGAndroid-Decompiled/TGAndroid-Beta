package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class l98 extends AnimatorListenerAdapter {
    public final byte a;
    public final m98 b;

    public l98(m98 m98Var, byte b) {
        this.a = b;
        this.b = m98Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        m98 m98Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) m98Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    m98Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) m98Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    m98Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) m98Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    m98Var.e = null;
                    return;
                }
                return;
        }
    }
}
