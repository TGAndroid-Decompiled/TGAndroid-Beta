package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class s48 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final j58 c;

    public s48(j58 j58Var, boolean z, byte b) {
        this.a = b;
        this.c = j58Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        j58 j58Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j58Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j58Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = j58Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j58Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        j58 j58Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j58Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        j58Var.O.setVisibility(4);
                        return;
                    } else {
                        j58Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = j58Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        j58Var.Q.setVisibility(4);
                        return;
                    } else {
                        j58Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
