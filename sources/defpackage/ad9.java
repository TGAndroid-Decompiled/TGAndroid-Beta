package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class ad9 extends AnimatorListenerAdapter {
    public final byte a;
    public final bd9 b;

    public ad9(bd9 bd9Var, byte b) {
        this.a = b;
        this.b = bd9Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        bd9 bd9Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = bd9Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bd9Var.s = null;
                    bd9Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = bd9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    bd9Var.s = null;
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
        bd9 bd9Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = bd9Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bd9Var.h = null;
                }
                v18.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = bd9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    bd9Var.s = null;
                    if (bd9Var.x) {
                        bd9Var.setLayerType(0, null);
                    }
                }
                v18.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = bd9Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    bd9Var.s = null;
                    cm.f3(new bb9(this, (byte) 3));
                }
                v18.e().k(102, 512);
                return;
        }
    }
}
