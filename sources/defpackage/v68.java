package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class v68 extends AnimatorListenerAdapter {
    public final byte a;
    public final w68 b;

    public v68(w68 w68Var, byte b) {
        this.a = b;
        this.b = w68Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w68 w68Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) w68Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w68Var.e = null;
                    return;
                }
                return;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) w68Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    w68Var.e = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) w68Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    w68Var.e = null;
                    return;
                }
                return;
        }
    }
}
