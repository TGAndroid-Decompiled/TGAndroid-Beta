package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vr4 extends AnimatorListenerAdapter {
    public final byte a;
    public final wr4 b;

    public vr4(wr4 wr4Var, byte b) {
        this.a = b;
        this.b = wr4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wr4 wr4Var = this.b;
        switch (b) {
            case 0:
                lq7.f(wr4Var.r.a).j(wr4Var.f);
                wr4Var.requestLayout();
                return;
            default:
                wr4Var.d = null;
                wr4Var.a = null;
                wr4Var.b = false;
                return;
        }
    }
}
