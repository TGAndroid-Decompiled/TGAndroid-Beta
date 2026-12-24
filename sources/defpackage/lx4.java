package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lx4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ox4 b;

    public lx4(ox4 ox4Var, byte b) {
        this.a = b;
        this.b = ox4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ox4 ox4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ox4Var.b.d = 0.0f;
                ox4Var.e0 = null;
                ox4Var.j(ox4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                ox4Var.b.d = 0.0f;
                ox4Var.e0 = null;
                ox4Var.j(ox4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                ox4Var.b.d = 0.0f;
                ox4Var.e0 = null;
                ox4Var.j(ox4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                ox4Var.b.d = 0.0f;
                ox4Var.e0 = null;
                ox4Var.j(ox4Var.M);
                return;
        }
    }
}
