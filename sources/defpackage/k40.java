package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k40 extends AnimatorListenerAdapter {
    public final byte a;
    public final y40 b;

    public k40(y40 y40Var, byte b) {
        this.a = b;
        this.b = y40Var;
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
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                y40Var.e2 = false;
                return;
            case 1:
                y40Var.a2.setVisibility(4);
                y40Var.b2.setImageBitmap(null);
                y40Var.e2 = false;
                return;
            default:
                return;
        }
    }

    private final void a(Animator animator) {
    }
}
