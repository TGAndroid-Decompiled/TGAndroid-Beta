package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class j58 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final b68 c;

    public j58(b68 b68Var, boolean z, byte b) {
        this.a = b;
        this.c = b68Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        b68 b68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = b68Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b68Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = b68Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    b68Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        b68 b68Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = b68Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        b68Var.O.setVisibility(4);
                        return;
                    } else {
                        b68Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = b68Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        b68Var.Q.setVisibility(4);
                        return;
                    } else {
                        b68Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
