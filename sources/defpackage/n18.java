package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n18 extends AnimatorListenerAdapter {
    public final byte a;
    public final q99 b;

    public n18(q99 q99Var, byte b) {
        this.a = b;
        this.b = q99Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q99 q99Var = this.b;
        switch (b) {
            case 0:
                ol.C2(q99Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                q99Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                q99Var.R = null;
                q99Var.o0 = 0.0f;
                q99Var.m0 = null;
                q99Var.invalidate();
                return;
        }
    }
}
