package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class v88 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final o98 c;

    public v88(o98 o98Var, boolean z, byte b) {
        this.a = b;
        this.c = o98Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        o98 o98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = o98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    o98Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = o98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    o98Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        o98 o98Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = o98Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        o98Var.O.setVisibility(4);
                        return;
                    } else {
                        o98Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = o98Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        o98Var.Q.setVisibility(4);
                        return;
                    } else {
                        o98Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
