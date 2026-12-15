package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class n61 extends AnimatorListenerAdapter {
    public final byte a;
    public final o61 b;

    public n61(o61 o61Var, byte b) {
        this.a = b;
        this.b = o61Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o61 o61Var = this.b;
        switch (b) {
            case 0:
                o61Var.N = false;
                o61Var.e.t(null, false, true);
                return;
            default:
                o61Var.U = 1.0f;
                o61Var.invalidate();
                return;
        }
    }
}
