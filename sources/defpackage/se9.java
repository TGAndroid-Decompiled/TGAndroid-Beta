package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class se9 extends AnimatorListenerAdapter {
    public final byte a;
    public final te9 b;

    public se9(te9 te9Var, byte b) {
        this.a = b;
        this.b = te9Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        te9 te9Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = te9Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    te9Var.s = null;
                    te9Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = te9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    te9Var.s = null;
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
        te9 te9Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = te9Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    te9Var.h = null;
                }
                j38.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = te9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    te9Var.s = null;
                    if (te9Var.x) {
                        te9Var.setLayerType(0, null);
                    }
                }
                j38.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = te9Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    te9Var.s = null;
                    cn.g3(new h99(this, (byte) 8));
                }
                j38.e().k(102, 512);
                return;
        }
    }
}
