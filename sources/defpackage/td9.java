package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class td9 extends AnimatorListenerAdapter {
    public final byte a;
    public final ud9 b;

    public td9(ud9 ud9Var, byte b) {
        this.a = b;
        this.b = ud9Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ud9 ud9Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = ud9Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ud9Var.s = null;
                    ud9Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = ud9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ud9Var.s = null;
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
        ud9 ud9Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ud9Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ud9Var.h = null;
                }
                v28.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = ud9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ud9Var.s = null;
                    if (ud9Var.x) {
                        ud9Var.setLayerType(0, null);
                    }
                }
                v28.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = ud9Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ud9Var.s = null;
                    cn.g3(new s69(this, (byte) 10));
                }
                v28.e().k(102, 512);
                return;
        }
    }
}
