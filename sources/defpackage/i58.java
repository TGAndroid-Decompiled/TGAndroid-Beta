package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class i58 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final a68 c;

    public i58(a68 a68Var, boolean z, byte b) {
        this.a = b;
        this.c = a68Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        a68 a68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = a68Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    a68Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = a68Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a68Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        a68 a68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = a68Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        a68Var.O.setVisibility(4);
                        return;
                    } else {
                        a68Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = a68Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        a68Var.Q.setVisibility(4);
                        return;
                    } else {
                        a68Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
