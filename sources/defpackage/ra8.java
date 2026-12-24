package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class ra8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final jb8 c;

    public ra8(jb8 jb8Var, boolean z, byte b) {
        this.a = b;
        this.c = jb8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        jb8 jb8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jb8Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jb8Var.N = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = jb8Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jb8Var.N = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        jb8 jb8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jb8Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        jb8Var.O.setVisibility(4);
                        return;
                    } else {
                        jb8Var.M.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = jb8Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        jb8Var.Q.setVisibility(4);
                        return;
                    } else {
                        jb8Var.P.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
