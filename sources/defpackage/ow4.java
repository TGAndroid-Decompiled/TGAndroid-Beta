package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ow4 extends AnimatorListenerAdapter {
    public final byte a;
    public final rw4 b;

    public ow4(rw4 rw4Var, byte b) {
        this.a = b;
        this.b = rw4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rw4 rw4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                rw4Var.b.d = 0.0f;
                rw4Var.e0 = null;
                rw4Var.j(rw4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                rw4Var.b.d = 0.0f;
                rw4Var.e0 = null;
                rw4Var.j(rw4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                rw4Var.b.d = 0.0f;
                rw4Var.e0 = null;
                rw4Var.j(rw4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                rw4Var.b.d = 0.0f;
                rw4Var.e0 = null;
                rw4Var.j(rw4Var.M);
                return;
        }
    }
}
