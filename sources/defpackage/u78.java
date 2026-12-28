package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class u78 extends AnimatorListenerAdapter {
    public final byte a;
    public final v78 b;

    public u78(v78 v78Var, byte b) {
        this.a = b;
        this.b = v78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) v78Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    v78Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) v78Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    v78Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) v78Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    v78Var.e = null;
                    return;
                }
                return;
        }
    }
}
