package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bx4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ex4 b;

    public bx4(ex4 ex4Var, byte b) {
        this.a = b;
        this.b = ex4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ex4 ex4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ex4Var.b.d = 0.0f;
                ex4Var.e0 = null;
                ex4Var.j(ex4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                ex4Var.b.d = 0.0f;
                ex4Var.e0 = null;
                ex4Var.j(ex4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                ex4Var.b.d = 0.0f;
                ex4Var.e0 = null;
                ex4Var.j(ex4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                ex4Var.b.d = 0.0f;
                ex4Var.e0 = null;
                ex4Var.j(ex4Var.M);
                return;
        }
    }
}
