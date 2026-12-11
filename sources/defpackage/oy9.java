package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oy9 extends AnimatorListenerAdapter {
    public final byte a;
    public final uy9 b;

    public oy9(uy9 uy9Var, byte b) {
        this.a = b;
        this.b = uy9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                uy9Var.Y = null;
                return;
            case 1:
                uy9Var.V = null;
                return;
            default:
                uy9Var.p0 = null;
                return;
        }
    }
}
