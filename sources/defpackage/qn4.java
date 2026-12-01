package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qn4 extends AnimatorListenerAdapter {
    public final byte a;
    public final xn4 b;

    public qn4(xn4 xn4Var, byte b) {
        this.a = b;
        this.b = xn4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xn4 xn4Var = this.b;
        switch (b) {
            case 0:
                xn4Var.a.c(false, true);
                return;
            default:
                xn4Var.y = null;
                return;
        }
    }
}
