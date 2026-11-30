package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class gz8 extends AnimatorListenerAdapter {
    public final byte a;
    public final hz8 b;

    public gz8(hz8 hz8Var, byte b) {
        this.a = b;
        this.b = hz8Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        hz8 hz8Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = hz8Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    hz8Var.s = null;
                    hz8Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = hz8Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    hz8Var.s = null;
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
        hz8 hz8Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = hz8Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    hz8Var.h = null;
                }
                ep7.e().k(100, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = hz8Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    hz8Var.s = null;
                    if (hz8Var.x) {
                        hz8Var.setLayerType(0, null);
                    }
                }
                ep7.e().k(100, 512);
                return;
            default:
                AnimatorSet animatorSet3 = hz8Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    hz8Var.s = null;
                    gl.d3(new om8(this, (byte) 19));
                }
                ep7.e().k(100, 512);
                return;
        }
    }
}
