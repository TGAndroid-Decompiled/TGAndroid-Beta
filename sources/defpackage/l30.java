package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l30 extends AnimatorListenerAdapter {
    public final byte a;
    public final z30 b;

    public l30(z30 z30Var, byte b) {
        this.a = b;
        this.b = z30Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b.u2 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                z30Var.e2 = false;
                return;
            case 1:
                z30Var.a2.setVisibility(4);
                z30Var.b2.setImageBitmap(null);
                z30Var.e2 = false;
                return;
            default:
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
