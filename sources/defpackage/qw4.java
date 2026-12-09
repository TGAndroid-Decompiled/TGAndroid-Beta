package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qw4 extends AnimatorListenerAdapter {
    public final byte a;
    public final tw4 b;

    public qw4(tw4 tw4Var, byte b) {
        this.a = b;
        this.b = tw4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tw4 tw4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                tw4Var.b.d = 0.0f;
                tw4Var.e0 = null;
                tw4Var.j(tw4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                tw4Var.b.d = 0.0f;
                tw4Var.e0 = null;
                tw4Var.j(tw4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                tw4Var.b.d = 0.0f;
                tw4Var.e0 = null;
                tw4Var.j(tw4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                tw4Var.b.d = 0.0f;
                tw4Var.e0 = null;
                tw4Var.j(tw4Var.M);
                return;
        }
    }
}
