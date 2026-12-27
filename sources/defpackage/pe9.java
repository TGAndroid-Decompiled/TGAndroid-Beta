package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class pe9 extends AnimatorListenerAdapter {
    public final byte a;
    public final qe9 b;

    public pe9(qe9 qe9Var, byte b) {
        this.a = b;
        this.b = qe9Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        qe9 qe9Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = qe9Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qe9Var.s = null;
                    qe9Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = qe9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qe9Var.s = null;
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qe9 qe9Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = qe9Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qe9Var.h = null;
                }
                e38.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = qe9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qe9Var.s = null;
                    if (qe9Var.x) {
                        qe9Var.setLayerType(0, null);
                    }
                }
                e38.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = qe9Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    qe9Var.s = null;
                    an.h3(new d99(this, (byte) 8));
                }
                e38.e().k(102, 512);
                return;
        }
    }
}
