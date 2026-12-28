package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class d98 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final u98 c;

    public d98(u98 u98Var, boolean z, byte b) {
        this.a = b;
        this.c = u98Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        u98 u98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = u98Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    u98Var.Q = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = u98Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    u98Var.Q = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        u98 u98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = u98Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        u98Var.R.setVisibility(4);
                        return;
                    } else {
                        u98Var.P.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = u98Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        u98Var.T.setVisibility(4);
                        return;
                    } else {
                        u98Var.S.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
