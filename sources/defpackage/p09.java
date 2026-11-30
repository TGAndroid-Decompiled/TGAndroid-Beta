package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class p09 extends AnimatorListenerAdapter {
    public final byte a;
    public final q09 b;

    public p09(q09 q09Var, byte b) {
        this.a = b;
        this.b = q09Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        q09 q09Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = q09Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q09Var.s = null;
                    q09Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = q09Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q09Var.s = null;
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
        q09 q09Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = q09Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q09Var.h = null;
                }
                lq7.e().k(100, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = q09Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q09Var.s = null;
                    if (q09Var.x) {
                        q09Var.setLayerType(0, null);
                    }
                }
                lq7.e().k(100, 512);
                return;
            default:
                AnimatorSet animatorSet3 = q09Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    q09Var.s = null;
                    hl.d3(new hk8(this, (byte) 19));
                }
                lq7.e().k(100, 512);
                return;
        }
    }
}
