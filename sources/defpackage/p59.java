package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class p59 extends AnimatorListenerAdapter {
    public final byte a;
    public final q59 b;

    public p59(q59 q59Var, byte b) {
        this.a = b;
        this.b = q59Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        q59 q59Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = q59Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q59Var.s = null;
                    q59Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = q59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q59Var.s = null;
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
        q59 q59Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = q59Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q59Var.h = null;
                }
                yv7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = q59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q59Var.s = null;
                    if (q59Var.x) {
                        q59Var.setLayerType(0, null);
                    }
                }
                yv7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = q59Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    q59Var.s = null;
                    nm.h3(new qy8(this, (byte) 11));
                }
                yv7.e().k(102, 512);
                return;
        }
    }
}
