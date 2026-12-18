package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class my4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ny4 b;

    public my4(ny4 ny4Var, byte b) {
        this.a = b;
        this.b = ny4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ny4 ny4Var = this.b;
        switch (b) {
            case 0:
                v18.f(ny4Var.r.a).j(ny4Var.f);
                ny4Var.requestLayout();
                return;
            default:
                ny4Var.d = null;
                ny4Var.a = null;
                ny4Var.b = false;
                return;
        }
    }
}
