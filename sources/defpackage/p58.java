package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class p58 extends AnimatorListenerAdapter {
    public final byte a;
    public final q58 b;

    public p58(q58 q58Var, byte b) {
        this.a = b;
        this.b = q58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q58 q58Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) q58Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q58Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) q58Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q58Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) q58Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    q58Var.e = null;
                    return;
                }
                return;
        }
    }
}
