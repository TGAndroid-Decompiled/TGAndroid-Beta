package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class k78 extends AnimatorListenerAdapter {
    public final byte a;
    public final l78 b;

    public k78(l78 l78Var, byte b) {
        this.a = b;
        this.b = l78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l78 l78Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) l78Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    l78Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) l78Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l78Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) l78Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    l78Var.e = null;
                    return;
                }
                return;
        }
    }
}
