package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class s39 extends AnimatorListenerAdapter {
    public final byte a;
    public final t39 b;

    public s39(t39 t39Var, byte b) {
        this.a = b;
        this.b = t39Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        t39 t39Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = t39Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t39Var.s = null;
                    t39Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = t39Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    t39Var.s = null;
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
        t39 t39Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = t39Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t39Var.h = null;
                }
                rt7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = t39Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    t39Var.s = null;
                    if (t39Var.x) {
                        t39Var.setLayerType(0, null);
                    }
                }
                rt7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = t39Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    t39Var.s = null;
                    pl.e3(new vj8(this, (byte) 27));
                }
                rt7.e().k(102, 512);
                return;
        }
    }
}
