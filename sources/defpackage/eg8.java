package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class eg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final wg8 c;

    public eg8(wg8 wg8Var, boolean z, byte b) {
        this.a = b;
        this.c = wg8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        wg8 wg8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = wg8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wg8Var.Q = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = wg8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    wg8Var.Q = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        wg8 wg8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = wg8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        wg8Var.R.setVisibility(4);
                        return;
                    } else {
                        wg8Var.P.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = wg8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        wg8Var.T.setVisibility(4);
                        return;
                    } else {
                        wg8Var.S.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
