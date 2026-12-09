package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class f88 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final w88 c;

    public f88(w88 w88Var, boolean z, byte b) {
        this.a = b;
        this.c = w88Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        w88 w88Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w88Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w88Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = w88Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    w88Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        w88 w88Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w88Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        w88Var.O.setVisibility(4);
                        return;
                    } else {
                        w88Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = w88Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        w88Var.Q.setVisibility(4);
                        return;
                    } else {
                        w88Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
