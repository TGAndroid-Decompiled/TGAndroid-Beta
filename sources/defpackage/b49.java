package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class b49 extends AnimatorListenerAdapter {
    public final byte a;
    public final c49 b;

    public b49(c49 c49Var, byte b) {
        this.a = b;
        this.b = c49Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        c49 c49Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = c49Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    c49Var.s = null;
                    c49Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = c49Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    c49Var.s = null;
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
        c49 c49Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = c49Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    c49Var.h = null;
                }
                yt7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = c49Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    c49Var.s = null;
                    if (c49Var.x) {
                        c49Var.setLayerType(0, null);
                    }
                }
                yt7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = c49Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    c49Var.s = null;
                    ul.e3(new dk8(this, (byte) 27));
                }
                yt7.e().k(102, 512);
                return;
        }
    }
}
