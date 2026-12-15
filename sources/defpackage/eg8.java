package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class eg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final hg8 b;

    public eg8(hg8 hg8Var, byte b) {
        this.a = b;
        this.b = hg8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hg8 hg8Var = this.b;
        switch (b) {
            case 0:
                hg8Var.s1 = null;
                return;
            default:
                hg8Var.t1 = null;
                return;
        }
    }
}
