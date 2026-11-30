package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class my7 extends AnimatorListenerAdapter {
    public final byte a;
    public final q69 b;

    public my7(q69 q69Var, byte b) {
        this.a = b;
        this.b = q69Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q69 q69Var = this.b;
        switch (b) {
            case 0:
                gl.C2(q69Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                q69Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                q69Var.R = null;
                q69Var.o0 = 0.0f;
                q69Var.m0 = null;
                q69Var.invalidate();
                return;
        }
    }
}
