package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class rz extends AnimatorListenerAdapter {
    public final byte a;
    public final v22 b;

    public rz(v22 v22Var, byte b) {
        this.a = b;
        this.b = v22Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = v22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    v22Var.y = null;
                    v22Var.H = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = v22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    v22Var.y = null;
                    v22Var.H = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        xxa xxaVar;
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = v22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    v22Var.y = null;
                    v22Var.H = (byte) 0;
                    nm.h3(new qz(this, (byte) 1));
                }
                yv7.e().k(102, 512);
                return;
            case 1:
                if (v22Var.D3 == animator) {
                    v22Var.D3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = v22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (xxaVar = v22Var.U3) != null && !xxaVar.f) {
                    up1 up1Var = v22Var.W3;
                    v22Var.W3 = null;
                    if (up1Var != null) {
                        up1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
