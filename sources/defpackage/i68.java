package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class i68 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final x68 c;

    public i68(x68 x68Var, boolean z, byte b) {
        this.a = b;
        this.c = x68Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        x68 x68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = x68Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    x68Var.Q = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = x68Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    x68Var.Q = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        x68 x68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = x68Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        x68Var.R.setVisibility(4);
                        return;
                    } else {
                        x68Var.P.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = x68Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        x68Var.T.setVisibility(4);
                        return;
                    } else {
                        x68Var.S.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
