package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class bz extends AnimatorListenerAdapter {
    public final byte a;
    public final u22 b;

    public bz(u22 u22Var, byte b) {
        this.a = b;
        this.b = u22Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = u22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    u22Var.y = null;
                    u22Var.E = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = u22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    u22Var.y = null;
                    u22Var.E = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        l1b l1bVar;
        byte b = this.a;
        u22 u22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = u22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    u22Var.y = null;
                    u22Var.E = (byte) 0;
                    bm.g3(new c1(this, (byte) 29));
                }
                xw7.e().k(102, 512);
                return;
            case 1:
                if (u22Var.A3 == animator) {
                    u22Var.A3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = u22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (l1bVar = u22Var.R3) != null && !l1bVar.f) {
                    op1 op1Var = u22Var.T3;
                    u22Var.T3 = null;
                    if (op1Var != null) {
                        op1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
