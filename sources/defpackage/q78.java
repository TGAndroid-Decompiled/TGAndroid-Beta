package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class q78 extends AnimatorListenerAdapter {
    public final byte a;
    public final r78 b;

    public q78(r78 r78Var, byte b) {
        this.a = b;
        this.b = r78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r78 r78Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) r78Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    r78Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) r78Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    r78Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) r78Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    r78Var.e = null;
                    return;
                }
                return;
        }
    }
}
