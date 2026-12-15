package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class o78 extends AnimatorListenerAdapter {
    public final byte a;
    public final p78 b;

    public o78(p78 p78Var, byte b) {
        this.a = b;
        this.b = p78Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p78 p78Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) p78Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    p78Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) p78Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    p78Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) p78Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    p78Var.e = null;
                    return;
                }
                return;
        }
    }
}
