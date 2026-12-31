package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q30 extends AnimatorListenerAdapter {
    public final byte a;
    public final e40 b;

    public q30(e40 e40Var, byte b) {
        this.a = b;
        this.b = e40Var;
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
        e40 e40Var = this.b;
        switch (b) {
            case 0:
                e40Var.e2 = false;
                return;
            case 1:
                e40Var.a2.setVisibility(4);
                e40Var.b2.setImageBitmap(null);
                e40Var.e2 = false;
                return;
            default:
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
