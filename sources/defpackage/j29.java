package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class j29 extends AnimatorListenerAdapter {
    public final byte a;
    public final k29 b;

    public j29(k29 k29Var, byte b) {
        this.a = b;
        this.b = k29Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        k29 k29Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = k29Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    k29Var.s = null;
                    k29Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = k29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    k29Var.s = null;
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
        k29 k29Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = k29Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    k29Var.h = null;
                }
                ds7.e().k(100, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = k29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    k29Var.s = null;
                    if (k29Var.x) {
                        k29Var.setLayerType(0, null);
                    }
                }
                ds7.e().k(100, 512);
                return;
            default:
                AnimatorSet animatorSet3 = k29Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    k29Var.s = null;
                    ol.d3(new qj8(this, (byte) 22));
                }
                ds7.e().k(100, 512);
                return;
        }
    }
}
