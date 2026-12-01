package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class f38 extends AnimatorListenerAdapter {
    public final byte a;
    public final g38 b;

    public f38(g38 g38Var, byte b) {
        this.a = b;
        this.b = g38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g38 g38Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) g38Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    g38Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) g38Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    g38Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) g38Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    g38Var.e = null;
                    return;
                }
                return;
        }
    }
}
