package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d58 extends AnimatorListenerAdapter {
    public final byte a;
    public final jd9 b;

    public d58(jd9 jd9Var, byte b) {
        this.a = b;
        this.b = jd9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jd9 jd9Var = this.b;
        switch (b) {
            case 0:
                bm.E2(jd9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                jd9Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                jd9Var.R = null;
                jd9Var.o0 = 0.0f;
                jd9Var.m0 = null;
                jd9Var.invalidate();
                return;
        }
    }
}
