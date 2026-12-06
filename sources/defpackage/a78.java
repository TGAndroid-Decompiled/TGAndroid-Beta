package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class a78 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final r78 c;

    public a78(r78 r78Var, boolean z, byte b) {
        this.a = b;
        this.c = r78Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        r78 r78Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = r78Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    r78Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = r78Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    r78Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        r78 r78Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = r78Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        r78Var.O.setVisibility(4);
                        return;
                    } else {
                        r78Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = r78Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        r78Var.Q.setVisibility(4);
                        return;
                    } else {
                        r78Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
