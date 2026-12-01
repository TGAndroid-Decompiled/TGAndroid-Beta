package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rc8 extends AnimatorListenerAdapter {
    public final byte a;
    public final tc8 b;

    public rc8(tc8 tc8Var, byte b) {
        this.a = b;
        this.b = tc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tc8 tc8Var = this.b;
        switch (b) {
            case 0:
                tc8Var.s = null;
                return;
            default:
                tc8Var.w = null;
                return;
        }
    }
}
