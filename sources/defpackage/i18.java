package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class i18 extends AnimatorListenerAdapter {
    public final byte a;
    public final j18 b;

    public i18(j18 j18Var, byte b) {
        this.a = b;
        this.b = j18Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j18 j18Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) j18Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j18Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) j18Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j18Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) j18Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    j18Var.e = null;
                    return;
                }
                return;
        }
    }
}
