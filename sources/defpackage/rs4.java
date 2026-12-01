package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rs4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ss4 b;

    public rs4(ss4 ss4Var, byte b) {
        this.a = b;
        this.b = ss4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ss4 ss4Var = this.b;
        switch (b) {
            case 0:
                kr7.f(ss4Var.r.a).j(ss4Var.f);
                ss4Var.requestLayout();
                return;
            default:
                ss4Var.d = null;
                ss4Var.a = null;
                ss4Var.b = false;
                return;
        }
    }
}
