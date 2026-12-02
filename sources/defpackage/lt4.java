package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lt4 extends AnimatorListenerAdapter {
    public final byte a;
    public final mt4 b;

    public lt4(mt4 mt4Var, byte b) {
        this.a = b;
        this.b = mt4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mt4 mt4Var = this.b;
        switch (b) {
            case 0:
                es7.f(mt4Var.r.a).j(mt4Var.f);
                mt4Var.requestLayout();
                return;
            default:
                mt4Var.d = null;
                mt4Var.a = null;
                mt4Var.b = false;
                return;
        }
    }
}
