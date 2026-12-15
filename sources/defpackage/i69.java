package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class i69 extends AnimatorListenerAdapter {
    public final byte a;
    public final j69 b;

    public i69(j69 j69Var, byte b) {
        this.a = b;
        this.b = j69Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        j69 j69Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = j69Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j69Var.s = null;
                    j69Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = j69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j69Var.s = null;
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
        j69 j69Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j69Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j69Var.h = null;
                }
                uv7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = j69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j69Var.s = null;
                    if (j69Var.x) {
                        j69Var.setLayerType(0, null);
                    }
                }
                uv7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = j69Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    j69Var.s = null;
                    bm.f3(new j49(this, (byte) 3));
                }
                uv7.e().k(102, 512);
                return;
        }
    }
}
