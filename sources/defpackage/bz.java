package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class bz extends AnimatorListenerAdapter {
    public final byte a;
    public final b32 b;

    public bz(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = b32Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b32Var.y = null;
                    b32Var.E = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = b32Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    b32Var.y = null;
                    b32Var.E = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        jza jzaVar;
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = b32Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b32Var.y = null;
                    b32Var.E = (byte) 0;
                    bm.f3(new c1(this, (byte) 29));
                }
                ov7.e().k(102, 512);
                return;
            case 1:
                if (b32Var.A3 == animator) {
                    b32Var.A3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = b32Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (jzaVar = b32Var.R3) != null && !jzaVar.f) {
                    ip1 ip1Var = b32Var.T3;
                    b32Var.T3 = null;
                    if (ip1Var != null) {
                        ip1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
