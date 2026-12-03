package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class ry extends AnimatorListenerAdapter {
    public final byte a;
    public final x22 b;

    public ry(x22 x22Var, byte b) {
        this.a = b;
        this.b = x22Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = x22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    x22Var.y = null;
                    x22Var.E = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = x22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    x22Var.y = null;
                    x22Var.E = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        nva nvaVar;
        byte b = this.a;
        x22 x22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = x22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    x22Var.y = null;
                    x22Var.E = (byte) 0;
                    pl.e3(new c1(this, (byte) 28));
                }
                es7.e().k(100, 512);
                return;
            case 1:
                if (x22Var.A3 == animator) {
                    x22Var.A3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = x22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (nvaVar = x22Var.R3) != null && !nvaVar.f) {
                    ko1 ko1Var = x22Var.T3;
                    x22Var.T3 = null;
                    if (ko1Var != null) {
                        ko1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
