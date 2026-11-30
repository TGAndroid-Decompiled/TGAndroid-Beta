package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class i28 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final z28 c;

    public i28(z28 z28Var, boolean z, byte b) {
        this.a = b;
        this.c = z28Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        z28 z28Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = z28Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    z28Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = z28Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    z28Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        z28 z28Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = z28Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        z28Var.O.setVisibility(4);
                        return;
                    } else {
                        z28Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = z28Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        z28Var.Q.setVisibility(4);
                        return;
                    } else {
                        z28Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
