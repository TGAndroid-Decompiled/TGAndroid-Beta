package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class p48 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final h58 c;

    public p48(h58 h58Var, boolean z, byte b) {
        this.a = b;
        this.c = h58Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        h58 h58Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = h58Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    h58Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = h58Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    h58Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        h58 h58Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = h58Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        h58Var.O.setVisibility(4);
                        return;
                    } else {
                        h58Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = h58Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        h58Var.Q.setVisibility(4);
                        return;
                    } else {
                        h58Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
