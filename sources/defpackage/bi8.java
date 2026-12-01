package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bi8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ci8 b;

    public bi8(ci8 ci8Var, byte b) {
        this.a = b;
        this.b = ci8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ci8 ci8Var = this.b;
        switch (b) {
            case 0:
                ci8Var.a.n.setVisibility(8);
                return;
            default:
                ci8Var.a.h.setVisibility(8);
                return;
        }
    }
}
