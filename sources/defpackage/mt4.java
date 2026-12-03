package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mt4 extends AnimatorListenerAdapter {
    public final byte a;
    public final nt4 b;

    public mt4(nt4 nt4Var, byte b) {
        this.a = b;
        this.b = nt4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nt4 nt4Var = this.b;
        switch (b) {
            case 0:
                es7.f(nt4Var.r.a).j(nt4Var.f);
                nt4Var.requestLayout();
                return;
            default:
                nt4Var.d = null;
                nt4Var.a = null;
                nt4Var.b = false;
                return;
        }
    }
}
