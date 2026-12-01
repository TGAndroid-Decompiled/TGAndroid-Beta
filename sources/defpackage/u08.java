package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class u08 extends AnimatorListenerAdapter {
    public final byte a;
    public final w89 b;

    public u08(w89 w89Var, byte b) {
        this.a = b;
        this.b = w89Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w89 w89Var = this.b;
        switch (b) {
            case 0:
                gl.C2(w89Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                w89Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                w89Var.R = null;
                w89Var.o0 = 0.0f;
                w89Var.m0 = null;
                w89Var.invalidate();
                return;
        }
    }
}
