package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l58 extends AnimatorListenerAdapter {
    public final byte a;
    public final vc9 b;

    public l58(vc9 vc9Var, byte b) {
        this.a = b;
        this.b = vc9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vc9 vc9Var = this.b;
        switch (b) {
            case 0:
                nm.F2(vc9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                vc9Var.P0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                vc9Var.U = null;
                vc9Var.r0 = 0.0f;
                vc9Var.p0 = null;
                vc9Var.invalidate();
                return;
        }
    }
}
