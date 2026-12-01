package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ss4 extends AnimatorListenerAdapter {
    public final byte a;
    public final ts4 b;

    public ss4(ts4 ts4Var, byte b) {
        this.a = b;
        this.b = ts4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ts4 ts4Var = this.b;
        switch (b) {
            case 0:
                nr7.f(ts4Var.r.a).j(ts4Var.f);
                ts4Var.requestLayout();
                return;
            default:
                ts4Var.d = null;
                ts4Var.a = null;
                ts4Var.b = false;
                return;
        }
    }
}
