package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fo8 extends AnimatorListenerAdapter {
    public final byte a;
    public final io8 b;

    public fo8(io8 io8Var, byte b) {
        this.a = b;
        this.b = io8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        io8 io8Var = this.b;
        switch (b) {
            case 0:
                io8Var.v1 = null;
                return;
            default:
                io8Var.w1 = null;
                return;
        }
    }
}
