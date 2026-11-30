package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class p38 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final g48 c;

    public p38(g48 g48Var, boolean z, byte b) {
        this.a = b;
        this.c = g48Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        g48 g48Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = g48Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    g48Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = g48Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    g48Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        g48 g48Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = g48Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        g48Var.O.setVisibility(4);
                        return;
                    } else {
                        g48Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = g48Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        g48Var.Q.setVisibility(4);
                        return;
                    } else {
                        g48Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
