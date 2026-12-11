package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class a59 extends AnimatorListenerAdapter {
    public final byte a;
    public final c59 b;

    public a59(c59 c59Var, byte b) {
        this.a = b;
        this.b = c59Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        c59 c59Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = c59Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    c59Var.s = null;
                    c59Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = c59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    c59Var.s = null;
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
        c59 c59Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = c59Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    c59Var.h = null;
                }
                ru7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = c59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    c59Var.s = null;
                    if (c59Var.x) {
                        c59Var.setLayerType(0, null);
                    }
                }
                ru7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = c59Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    c59Var.s = null;
                    am.f3(new b59(this, (byte) 0));
                }
                ru7.e().k(102, 512);
                return;
        }
    }
}
