package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class h79 extends AnimatorListenerAdapter {
    public final byte a;
    public final i79 b;

    public h79(i79 i79Var, byte b) {
        this.a = b;
        this.b = i79Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        i79 i79Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = i79Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i79Var.s = null;
                    i79Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = i79Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i79Var.s = null;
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
        i79 i79Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = i79Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i79Var.h = null;
                }
                ex7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = i79Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i79Var.s = null;
                    if (i79Var.x) {
                        i79Var.setLayerType(0, null);
                    }
                }
                ex7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = i79Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    i79Var.s = null;
                    nm.h3(new gz8(this, (byte) 13));
                }
                ex7.e().k(102, 512);
                return;
        }
    }
}
