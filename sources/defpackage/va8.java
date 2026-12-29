package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class va8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final mb8 c;

    public va8(mb8 mb8Var, boolean z, byte b) {
        this.a = b;
        this.c = mb8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        mb8 mb8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = mb8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    mb8Var.Q = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = mb8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    mb8Var.Q = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        mb8 mb8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = mb8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        mb8Var.R.setVisibility(4);
                        return;
                    } else {
                        mb8Var.P.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = mb8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        mb8Var.T.setVisibility(4);
                        return;
                    } else {
                        mb8Var.S.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
