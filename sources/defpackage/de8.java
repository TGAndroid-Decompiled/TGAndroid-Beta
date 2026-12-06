package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class de8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ge8 b;

    public de8(ge8 ge8Var, byte b) {
        this.a = b;
        this.b = ge8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ge8 ge8Var = this.b;
        switch (b) {
            case 0:
                ge8Var.s1 = null;
                return;
            default:
                ge8Var.t1 = null;
                return;
        }
    }
}
