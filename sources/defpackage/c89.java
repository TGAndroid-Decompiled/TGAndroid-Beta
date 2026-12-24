package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class c89 extends AnimatorListenerAdapter {
    public final byte a;
    public final d89 b;

    public c89(d89 d89Var, byte b) {
        this.a = b;
        this.b = d89Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        d89 d89Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = d89Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d89Var.s = null;
                    d89Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = d89Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d89Var.s = null;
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
        d89 d89Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = d89Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d89Var.h = null;
                }
                xw7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = d89Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d89Var.s = null;
                    if (d89Var.x) {
                        d89Var.setLayerType(0, null);
                    }
                }
                xw7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = d89Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    d89Var.s = null;
                    bm.g3(new j69(this, (byte) 1));
                }
                xw7.e().k(102, 512);
                return;
        }
    }
}
