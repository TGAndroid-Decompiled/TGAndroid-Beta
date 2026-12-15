package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ou4 extends AnimatorListenerAdapter {
    public final byte a;
    public final pu4 b;

    public ou4(pu4 pu4Var, byte b) {
        this.a = b;
        this.b = pu4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pu4 pu4Var = this.b;
        switch (b) {
            case 0:
                ov7.f(pu4Var.r.a).j(pu4Var.f);
                pu4Var.requestLayout();
                return;
            default:
                pu4Var.d = null;
                pu4Var.a = null;
                pu4Var.b = false;
                return;
        }
    }
}
