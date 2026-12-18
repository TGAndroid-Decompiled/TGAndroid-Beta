package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class ge8 extends AnimatorListenerAdapter {
    public final byte a;
    public final he8 b;

    public ge8(he8 he8Var, byte b) {
        this.a = b;
        this.b = he8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        he8 he8Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) he8Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    he8Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) he8Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    he8Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) he8Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    he8Var.e = null;
                    return;
                }
                return;
        }
    }
}
