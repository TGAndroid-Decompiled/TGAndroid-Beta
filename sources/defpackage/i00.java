package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
public final class i00 extends AnimatorListenerAdapter {
    public final byte a;
    public final a52 b;

    public i00(a52 a52Var, byte b) {
        this.a = b;
        this.b = a52Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = a52Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    a52Var.y = null;
                    a52Var.H = (byte) 0;
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationCancel(animator);
                return;
            case 2:
                AnimatorSet animatorSet2 = a52Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    a52Var.y = null;
                    a52Var.H = (byte) 0;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        g9b g9bVar;
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = a52Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    a52Var.y = null;
                    a52Var.H = (byte) 0;
                    cn.g3(new h00(this, (byte) 1));
                }
                j38.e().k(102, 512);
                return;
            case 1:
                if (a52Var.D3 == animator) {
                    a52Var.D3 = null;
                    return;
                }
                return;
            default:
                AnimatorSet animatorSet2 = a52Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (g9bVar = a52Var.U3) != null && !g9bVar.f) {
                    jr1 jr1Var = a52Var.W3;
                    a52Var.W3 = null;
                    if (jr1Var != null) {
                        jr1Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
