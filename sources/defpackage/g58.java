package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g58 extends AnimatorListenerAdapter {
    public final byte a;
    public final md9 b;

    public g58(md9 md9Var, byte b) {
        this.a = b;
        this.b = md9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        md9 md9Var = this.b;
        switch (b) {
            case 0:
                bm.E2(md9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                md9Var.M0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                md9Var.R = null;
                md9Var.o0 = 0.0f;
                md9Var.m0 = null;
                md9Var.invalidate();
                return;
        }
    }
}
