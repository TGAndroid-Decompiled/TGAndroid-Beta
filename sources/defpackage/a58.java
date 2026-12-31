package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class a58 extends AnimatorListenerAdapter {
    public final byte a;
    public final b58 b;

    public a58(b58 b58Var, byte b) {
        this.a = b;
        this.b = b58Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b58 b58Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) b58Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b58Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) b58Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    b58Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) b58Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    b58Var.e = null;
                    return;
                }
                return;
        }
    }
}
