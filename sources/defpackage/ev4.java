package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ev4 extends AnimatorListenerAdapter {
    public final byte a;
    public final hv4 b;

    public ev4(hv4 hv4Var, byte b) {
        this.a = b;
        this.b = hv4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hv4 hv4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hv4Var.b.d = 0.0f;
                hv4Var.e0 = null;
                hv4Var.j(hv4Var.M);
                return;
            case 1:
                super.onAnimationEnd(animator);
                hv4Var.b.d = 0.0f;
                hv4Var.e0 = null;
                hv4Var.j(hv4Var.M);
                return;
            case 2:
                super.onAnimationEnd(animator);
                hv4Var.b.d = 0.0f;
                hv4Var.e0 = null;
                hv4Var.j(hv4Var.M);
                return;
            default:
                super.onAnimationEnd(animator);
                hv4Var.b.d = 0.0f;
                hv4Var.e0 = null;
                hv4Var.j(hv4Var.M);
                return;
        }
    }
}
