package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final xg8 b;

    public vg8(xg8 xg8Var, byte b) {
        this.a = b;
        this.b = xg8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xg8 xg8Var = this.b;
        switch (b) {
            case 0:
                xg8Var.s = null;
                return;
            default:
                xg8Var.w = null;
                return;
        }
    }
}
