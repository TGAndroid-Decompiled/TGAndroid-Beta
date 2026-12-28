package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hy4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ky4 b;

    public hy4(ky4 ky4Var, byte b) {
        this.a = b;
        this.b = ky4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ky4 ky4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ky4Var.b.d = 0.0f;
                ky4Var.h0 = null;
                ky4Var.j(ky4Var.P);
                return;
            case 1:
                super.onAnimationEnd(animator);
                ky4Var.b.d = 0.0f;
                ky4Var.h0 = null;
                ky4Var.j(ky4Var.P);
                return;
            case 2:
                super.onAnimationEnd(animator);
                ky4Var.b.d = 0.0f;
                ky4Var.h0 = null;
                ky4Var.j(ky4Var.P);
                return;
            default:
                super.onAnimationEnd(animator);
                ky4Var.b.d = 0.0f;
                ky4Var.h0 = null;
                ky4Var.j(ky4Var.P);
                return;
        }
    }
}
