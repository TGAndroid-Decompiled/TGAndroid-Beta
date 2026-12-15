package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class f69 extends AnimatorListenerAdapter {
    public final byte a;
    public final g69 b;

    public f69(g69 g69Var, byte b) {
        this.a = b;
        this.b = g69Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        g69 g69Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = g69Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    g69Var.s = null;
                    g69Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = g69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    g69Var.s = null;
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
        g69 g69Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = g69Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    g69Var.h = null;
                }
                rv7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = g69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    g69Var.s = null;
                    if (g69Var.x) {
                        g69Var.setLayerType(0, null);
                    }
                }
                rv7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = g69Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    g69Var.s = null;
                    bm.f3(new i49(this, (byte) 2));
                }
                rv7.e().k(102, 512);
                return;
        }
    }
}
