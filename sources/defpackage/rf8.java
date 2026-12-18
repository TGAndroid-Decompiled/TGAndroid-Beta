package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class rf8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final lg8 c;

    public rf8(lg8 lg8Var, boolean z, byte b) {
        this.a = b;
        this.c = lg8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        lg8 lg8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = lg8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    lg8Var.Q = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = lg8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    lg8Var.Q = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        lg8 lg8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = lg8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        lg8Var.R.setVisibility(4);
                        return;
                    } else {
                        lg8Var.P.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = lg8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        lg8Var.T.setVisibility(4);
                        return;
                    } else {
                        lg8Var.S.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
