package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class uf8 extends AnimatorListenerAdapter {
    public final byte a;
    public final vf8 b;

    public uf8(vf8 vf8Var, byte b) {
        this.a = b;
        this.b = vf8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vf8 vf8Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) vf8Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vf8Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) vf8Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    vf8Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) vf8Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    vf8Var.e = null;
                    return;
                }
                return;
        }
    }
}
