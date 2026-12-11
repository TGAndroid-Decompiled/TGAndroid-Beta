package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class k68 extends AnimatorListenerAdapter {
    public final byte a;
    public final l68 b;

    public k68(l68 l68Var, byte b) {
        this.a = b;
        this.b = l68Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l68 l68Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) l68Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    l68Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) l68Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l68Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) l68Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    l68Var.e = null;
                    return;
                }
                return;
        }
    }
}
