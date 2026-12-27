package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final vl9 b;

    public fd8(vl9 vl9Var, byte b) {
        this.a = b;
        this.b = vl9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vl9 vl9Var = this.b;
        switch (b) {
            case 0:
                an.F2(vl9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                vl9Var.P0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                vl9Var.U = null;
                vl9Var.r0 = 0.0f;
                vl9Var.p0 = null;
                vl9Var.invalidate();
                return;
        }
    }
}
