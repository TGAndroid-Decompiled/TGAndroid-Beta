package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class by9 extends AnimatorListenerAdapter {
    public final byte a;
    public final hy9 b;

    public by9(hy9 hy9Var, byte b) {
        this.a = b;
        this.b = hy9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hy9 hy9Var = this.b;
        switch (b) {
            case 0:
                hy9Var.Y = null;
                return;
            case 1:
                hy9Var.V = null;
                return;
            default:
                hy9Var.p0 = null;
                return;
        }
    }
}
