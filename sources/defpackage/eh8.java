package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class eh8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final wh8 c;

    public eh8(wh8 wh8Var, boolean z, byte b) {
        this.a = b;
        this.c = wh8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        wh8 wh8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = wh8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wh8Var.Q = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = wh8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    wh8Var.Q = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        wh8 wh8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = wh8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        wh8Var.R.setVisibility(4);
                        return;
                    } else {
                        wh8Var.P.getContentView().setVisibility(4);
                        return;
                    }
                }
                return;
            default:
                AnimatorSet animatorSet2 = wh8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        wh8Var.T.setVisibility(4);
                        return;
                    } else {
                        wh8Var.S.setVisibility(4);
                        return;
                    }
                }
                return;
        }
    }
}
