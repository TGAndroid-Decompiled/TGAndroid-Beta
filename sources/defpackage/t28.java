package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t28 extends AnimatorListenerAdapter {
    public final byte a;
    public final c99 b;

    public t28(c99 c99Var, byte b) {
        this.a = b;
        this.b = c99Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        c99 c99Var = this.b;
        switch (b) {
            case 0:
                pm.F2(c99Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                c99Var.P0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                c99Var.U = null;
                c99Var.r0 = 0.0f;
                c99Var.p0 = null;
                c99Var.invalidate();
                return;
        }
    }
}
