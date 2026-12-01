package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class i38 extends AnimatorListenerAdapter {
    public final byte a;
    public final j38 b;

    public i38(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) j38Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j38Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) j38Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j38Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) j38Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    j38Var.e = null;
                    return;
                }
                return;
        }
    }
}
