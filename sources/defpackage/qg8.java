package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qg8 extends AnimatorListenerAdapter {
    public final byte a;
    public final sg8 b;

    public qg8(sg8 sg8Var, byte b) {
        this.a = b;
        this.b = sg8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sg8 sg8Var = this.b;
        switch (b) {
            case 0:
                sg8Var.s = null;
                return;
            default:
                sg8Var.w = null;
                return;
        }
    }
}
