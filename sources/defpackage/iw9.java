package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class iw9 extends AnimatorListenerAdapter {
    public final byte a;
    public final ow9 b;

    public iw9(ow9 ow9Var, byte b) {
        this.a = b;
        this.b = ow9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ow9 ow9Var = this.b;
        switch (b) {
            case 0:
                ow9Var.Y = null;
                return;
            case 1:
                ow9Var.V = null;
                return;
            default:
                ow9Var.p0 = null;
                return;
        }
    }
}
