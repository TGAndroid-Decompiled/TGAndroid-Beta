package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qr4 extends AnimatorListenerAdapter {
    public final byte a;
    public final rr4 b;

    public qr4(rr4 rr4Var, byte b) {
        this.a = b;
        this.b = rr4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rr4 rr4Var = this.b;
        switch (b) {
            case 0:
                ep7.f(rr4Var.r.a).j(rr4Var.f);
                rr4Var.requestLayout();
                return;
            default:
                rr4Var.d = null;
                rr4Var.a = null;
                rr4Var.b = false;
                return;
        }
    }
}
