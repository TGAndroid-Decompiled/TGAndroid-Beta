package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ig8 b;

    public fg8(ig8 ig8Var, byte b) {
        this.a = b;
        this.b = ig8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ig8 ig8Var = this.b;
        switch (b) {
            case 0:
                ig8Var.s1 = null;
                return;
            default:
                ig8Var.t1 = null;
                return;
        }
    }
}
