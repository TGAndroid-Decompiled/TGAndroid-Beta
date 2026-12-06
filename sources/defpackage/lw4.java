package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lw4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ow4 b;

    public lw4(ow4 ow4Var, byte b) {
        this.a = b;
        this.b = ow4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ow4 ow4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ow4Var.b.d = 0.0f;
                ow4Var.e0 = null;
                ow4Var.j(ow4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                ow4Var.b.d = 0.0f;
                ow4Var.e0 = null;
                ow4Var.j(ow4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                ow4Var.b.d = 0.0f;
                ow4Var.e0 = null;
                ow4Var.j(ow4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                ow4Var.b.d = 0.0f;
                ow4Var.e0 = null;
                ow4Var.j(ow4Var.M);
                return;
        }
    }
}
