package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class b98 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final u98 c;

    public b98(u98 u98Var, boolean z, byte b) {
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
                AnimatorSet animatorSet = u98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    u98Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = u98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    u98Var.N = null;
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
                AnimatorSet animatorSet = u98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        u98Var.O.setVisibility(4);
                        return;
                    } else {
                        u98Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = u98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        u98Var.Q.setVisibility(4);
                        return;
                    } else {
                        u98Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
