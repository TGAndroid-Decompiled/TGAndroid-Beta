package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class k61 extends AnimatorListenerAdapter {
    public final byte a;
    public final l61 b;

    public k61(l61 l61Var, byte b) {
        this.a = b;
        this.b = l61Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l61 l61Var = this.b;
        switch (b) {
            case 0:
                l61Var.N = false;
                l61Var.e.t(null, false, true);
                return;
            default:
                l61Var.U = 1.0f;
                l61Var.invalidate();
                return;
        }
    }
}
