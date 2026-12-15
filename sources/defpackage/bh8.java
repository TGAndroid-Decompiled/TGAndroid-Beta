package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bh8 extends AnimatorListenerAdapter {
    public final byte a;
    public final dh8 b;

    public bh8(dh8 dh8Var, byte b) {
        this.a = b;
        this.b = dh8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dh8 dh8Var = this.b;
        switch (b) {
            case 0:
                dh8Var.s = null;
                return;
            default:
                dh8Var.w = null;
                return;
        }
    }
}
