package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pu9 extends AnimatorListenerAdapter {
    public final byte a;
    public final vu9 b;

    public pu9(vu9 vu9Var, byte b) {
        this.a = b;
        this.b = vu9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vu9 vu9Var = this.b;
        switch (b) {
            case 0:
                vu9Var.Y = null;
                return;
            case 1:
                vu9Var.V = null;
                return;
            default:
                vu9Var.p0 = null;
                return;
        }
    }
}
