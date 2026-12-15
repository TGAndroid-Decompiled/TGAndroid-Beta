package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gx4 extends AnimatorListenerAdapter {
    public final byte a;
    public final jx4 b;

    public gx4(jx4 jx4Var, byte b) {
        this.a = b;
        this.b = jx4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jx4 jx4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                jx4Var.b.d = 0.0f;
                jx4Var.e0 = null;
                jx4Var.j(jx4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                jx4Var.b.d = 0.0f;
                jx4Var.e0 = null;
                jx4Var.j(jx4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                jx4Var.b.d = 0.0f;
                jx4Var.e0 = null;
                jx4Var.j(jx4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                jx4Var.b.d = 0.0f;
                jx4Var.e0 = null;
                jx4Var.j(jx4Var.M);
                return;
        }
    }
}
