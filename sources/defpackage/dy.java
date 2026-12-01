package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class dy extends AnimatorListenerAdapter {
    public final byte a;
    public final j22 b;

    public dy(j22 j22Var, byte b) {
        this.a = b;
        this.b = j22Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j22Var.y = null;
                    j22Var.E = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = j22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j22Var.y = null;
                    j22Var.E = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        qua quaVar;
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j22Var.y = null;
                    j22Var.E = (byte) 0;
                    gl.d3(new c1(this, (byte) 28));
                }
                kr7.e().k(100, 512);
                return;
            case 1:
                if (j22Var.A3 == animator) {
                    j22Var.A3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = j22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (quaVar = j22Var.R3) != null && !quaVar.f) {
                    co1 co1Var = j22Var.T3;
                    j22Var.T3 = null;
                    if (co1Var != null) {
                        co1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
