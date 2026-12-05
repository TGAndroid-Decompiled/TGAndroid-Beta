package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class t68 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final k78 c;

    public t68(k78 k78Var, boolean z, byte b) {
        this.a = b;
        this.c = k78Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        k78 k78Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = k78Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    k78Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = k78Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    k78Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        k78 k78Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = k78Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        k78Var.O.setVisibility(4);
                        return;
                    } else {
                        k78Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = k78Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        k78Var.Q.setVisibility(4);
                        return;
                    } else {
                        k78Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
