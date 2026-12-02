package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o18 extends AnimatorListenerAdapter {
    public final byte a;
    public final r99 b;

    public o18(r99 r99Var, byte b) {
        this.a = b;
        this.b = r99Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r99 r99Var = this.b;
        switch (b) {
            case 0:
                ol.C2(r99Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                r99Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                r99Var.R = null;
                r99Var.o0 = 0.0f;
                r99Var.m0 = null;
                r99Var.invalidate();
                return;
        }
    }
}
