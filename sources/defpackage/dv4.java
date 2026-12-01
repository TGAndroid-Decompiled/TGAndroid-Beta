package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dv4 extends AnimatorListenerAdapter {
    public final byte a;
    public final gv4 b;

    public dv4(gv4 gv4Var, byte b) {
        this.a = b;
        this.b = gv4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gv4 gv4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gv4Var.b.d = 0.0f;
                gv4Var.e0 = null;
                gv4Var.j(gv4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                gv4Var.b.d = 0.0f;
                gv4Var.e0 = null;
                gv4Var.j(gv4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                gv4Var.b.d = 0.0f;
                gv4Var.e0 = null;
                gv4Var.j(gv4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                gv4Var.b.d = 0.0f;
                gv4Var.e0 = null;
                gv4Var.j(gv4Var.M);
                return;
        }
    }
}
