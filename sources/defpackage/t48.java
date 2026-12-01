package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class t48 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final l58 c;

    public t48(l58 l58Var, boolean z, byte b) {
        this.a = b;
        this.c = l58Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        l58 l58Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = l58Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    l58Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = l58Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l58Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        l58 l58Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = l58Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        l58Var.O.setVisibility(4);
                        return;
                    } else {
                        l58Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = l58Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        l58Var.Q.setVisibility(4);
                        return;
                    } else {
                        l58Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
