package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kc8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bl9 b;

    public kc8(bl9 bl9Var, byte b) {
        this.a = b;
        this.b = bl9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bl9 bl9Var = this.b;
        switch (b) {
            case 0:
                cn.F2(bl9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                bl9Var.P0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                bl9Var.U = null;
                bl9Var.r0 = 0.0f;
                bl9Var.p0 = null;
                bl9Var.invalidate();
                return;
        }
    }
}
