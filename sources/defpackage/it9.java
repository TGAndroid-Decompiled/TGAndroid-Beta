package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class it9 extends AnimatorListenerAdapter {
    public final byte a;
    public final ot9 b;

    public it9(ot9 ot9Var, byte b) {
        this.a = b;
        this.b = ot9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ot9 ot9Var = this.b;
        switch (b) {
            case 0:
                ot9Var.Y = null;
                return;
            case 1:
                ot9Var.V = null;
                return;
            default:
                ot9Var.p0 = null;
                return;
        }
    }
}
