package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class ue8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ve8 b;

    public ue8(ve8 ve8Var, byte b) {
        this.a = b;
        this.b = ve8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ve8 ve8Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) ve8Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ve8Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) ve8Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ve8Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) ve8Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ve8Var.e = null;
                    return;
                }
                return;
        }
    }
}
