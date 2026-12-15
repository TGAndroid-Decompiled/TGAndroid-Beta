package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class c69 extends AnimatorListenerAdapter {
    public final byte a;
    public final d69 b;

    public c69(d69 d69Var, byte b) {
        this.a = b;
        this.b = d69Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        d69 d69Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = d69Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d69Var.s = null;
                    d69Var.getClass();
                    return;
                }
                return;
            case 2:
                AnimatorSet animatorSet2 = d69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d69Var.s = null;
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
        d69 d69Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = d69Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d69Var.h = null;
                }
                ov7.e().k(102, 512);
                return;
            case 1:
                AnimatorSet animatorSet2 = d69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d69Var.s = null;
                    if (d69Var.x) {
                        d69Var.setLayerType(0, null);
                    }
                }
                ov7.e().k(102, 512);
                return;
            default:
                AnimatorSet animatorSet3 = d69Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    d69Var.s = null;
                    bm.f3(new f49(this, (byte) 2));
                }
                ov7.e().k(102, 512);
                return;
        }
    }
}
