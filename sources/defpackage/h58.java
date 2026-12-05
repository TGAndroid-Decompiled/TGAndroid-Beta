package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class h58 extends AnimatorListenerAdapter {
    public final byte a;
    public final i58 b;

    public h58(i58 i58Var, byte b) {
        this.a = b;
        this.b = i58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i58 i58Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) i58Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i58Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) i58Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i58Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) i58Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    i58Var.e = null;
                    return;
                }
                return;
        }
    }
}
