package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class s28 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final j38 c;

    public s28(j38 j38Var, boolean z, byte b) {
        this.a = b;
        this.c = j38Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        j38 j38Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j38Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j38Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = j38Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j38Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        j38 j38Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j38Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        j38Var.O.setVisibility(4);
                        return;
                    } else {
                        j38Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = j38Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        j38Var.Q.setVisibility(4);
                        return;
                    } else {
                        j38Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
