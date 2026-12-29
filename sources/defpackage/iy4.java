package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class iy4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ly4 b;

    public iy4(ly4 ly4Var, byte b) {
        this.a = b;
        this.b = ly4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ly4 ly4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ly4Var.b.d = 0.0f;
                ly4Var.h0 = null;
                ly4Var.j(ly4Var.P);
                return;
            case 1:
                super.onAnimationEnd(animator);
                ly4Var.b.d = 0.0f;
                ly4Var.h0 = null;
                ly4Var.j(ly4Var.P);
                return;
            case 2:
                super.onAnimationEnd(animator);
                ly4Var.b.d = 0.0f;
                ly4Var.h0 = null;
                ly4Var.j(ly4Var.P);
                return;
            default:
                super.onAnimationEnd(animator);
                ly4Var.b.d = 0.0f;
                ly4Var.h0 = null;
                ly4Var.j(ly4Var.P);
                return;
        }
    }
}
