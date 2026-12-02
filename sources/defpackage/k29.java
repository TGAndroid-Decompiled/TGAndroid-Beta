package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class k29 extends AnimatorListenerAdapter {
    public final byte a;
    public final l29 b;

    public k29(l29 l29Var, byte b) {
        this.a = b;
        this.b = l29Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        l29 l29Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = l29Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    l29Var.s = null;
                    l29Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = l29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l29Var.s = null;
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
        l29 l29Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = l29Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    l29Var.h = null;
                }
                es7.e().k(100, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = l29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l29Var.s = null;
                    if (l29Var.x) {
                        l29Var.setLayerType(0, null);
                    }
                }
                es7.e().k(100, 512);
                return;
            default:
                AnimatorSet animatorSet3 = l29Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    l29Var.s = null;
                    ol.d3(new rj8(this, (byte) 22));
                }
                es7.e().k(100, 512);
                return;
        }
    }
}
