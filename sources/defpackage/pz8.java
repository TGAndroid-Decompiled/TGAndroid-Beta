package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class pz8 extends AnimatorListenerAdapter {
    public final byte a;
    public final qz8 b;

    public pz8(qz8 qz8Var, byte b) {
        this.a = b;
        this.b = qz8Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        qz8 qz8Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = qz8Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qz8Var.s = null;
                    qz8Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = qz8Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qz8Var.s = null;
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
        qz8 qz8Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = qz8Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qz8Var.h = null;
                }
                op7.e().k(100, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = qz8Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qz8Var.s = null;
                    if (qz8Var.x) {
                        qz8Var.setLayerType(0, null);
                    }
                }
                op7.e().k(100, 512);
                return;
            default:
                AnimatorSet animatorSet3 = qz8Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    qz8Var.s = null;
                    hm.c3(new aj8(this, (byte) 20));
                }
                op7.e().k(100, 512);
                return;
        }
    }
}
