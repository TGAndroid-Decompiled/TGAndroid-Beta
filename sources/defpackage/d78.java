package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class d78 extends AnimatorListenerAdapter {
    public final byte a;
    public final ne9 b;

    public d78(ne9 ne9Var, byte b) {
        this.a = b;
        this.b = ne9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ne9 ne9Var = this.b;
        switch (b) {
            case 0:
                nm.F2(ne9Var);
                return;
            case 1:
                super.onAnimationEnd(animator);
                ne9Var.P0.e();
                return;
            default:
                super.onAnimationEnd(animator);
                ne9Var.U = null;
                ne9Var.r0 = 0.0f;
                ne9Var.p0 = null;
                ne9Var.invalidate();
                return;
        }
    }
}
