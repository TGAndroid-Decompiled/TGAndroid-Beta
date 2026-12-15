package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dx4 extends AnimatorListenerAdapter {
    public final byte a;
    public final gx4 b;

    public dx4(gx4 gx4Var, byte b) {
        this.a = b;
        this.b = gx4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gx4 gx4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gx4Var.b.d = 0.0f;
                gx4Var.e0 = null;
                gx4Var.j(gx4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                gx4Var.b.d = 0.0f;
                gx4Var.e0 = null;
                gx4Var.j(gx4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                gx4Var.b.d = 0.0f;
                gx4Var.e0 = null;
                gx4Var.j(gx4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                gx4Var.b.d = 0.0f;
                gx4Var.e0 = null;
                gx4Var.j(gx4Var.M);
                return;
        }
    }
}
