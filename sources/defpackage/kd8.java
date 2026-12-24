package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final bm9 b;

    public kd8(bm9 bm9Var, byte b) {
        this.a = b;
        this.b = bm9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bm9 bm9Var = this.b;
        switch (b) {
            case 0:
                cn.F2(bm9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                bm9Var.P0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                bm9Var.U = null;
                bm9Var.r0 = 0.0f;
                bm9Var.p0 = null;
                bm9Var.invalidate();
                return;
        }
    }
}
