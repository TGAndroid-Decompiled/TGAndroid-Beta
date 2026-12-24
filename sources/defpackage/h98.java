package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class h98 extends AnimatorListenerAdapter {
    public final byte a;
    public final i98 b;

    public h98(i98 i98Var, byte b) {
        this.a = b;
        this.b = i98Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i98 i98Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) i98Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i98Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) i98Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i98Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) i98Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    i98Var.e = null;
                    return;
                }
                return;
        }
    }
}
