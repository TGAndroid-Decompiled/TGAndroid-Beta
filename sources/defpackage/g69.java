package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class g69 extends AnimatorListenerAdapter {
    public final byte a;
    public final h69 b;

    public g69(h69 h69Var, byte b) {
        this.a = b;
        this.b = h69Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        h69 h69Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = h69Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    h69Var.s = null;
                    h69Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = h69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    h69Var.s = null;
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
        h69 h69Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = h69Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    h69Var.h = null;
                }
                sv7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = h69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    h69Var.s = null;
                    if (h69Var.x) {
                        h69Var.setLayerType(0, null);
                    }
                }
                sv7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = h69Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    h69Var.s = null;
                    bm.f3(new j49(this, (byte) 2));
                }
                sv7.e().k(102, 512);
                return;
        }
    }
}
