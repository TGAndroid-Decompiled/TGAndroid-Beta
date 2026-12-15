package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ex4 extends AnimatorListenerAdapter {
    public final byte a;
    public final hx4 b;

    public ex4(hx4 hx4Var, byte b) {
        this.a = b;
        this.b = hx4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hx4 hx4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hx4Var.b.d = 0.0f;
                hx4Var.e0 = null;
                hx4Var.j(hx4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                hx4Var.b.d = 0.0f;
                hx4Var.e0 = null;
                hx4Var.j(hx4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                hx4Var.b.d = 0.0f;
                hx4Var.e0 = null;
                hx4Var.j(hx4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                hx4Var.b.d = 0.0f;
                hx4Var.e0 = null;
                hx4Var.j(hx4Var.M);
                return;
        }
    }
}
