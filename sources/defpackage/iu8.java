package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class iu8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ju8 b;

    public iu8(ju8 ju8Var, byte b) {
        this.a = b;
        this.b = ju8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ju8 ju8Var = this.b;
        switch (b) {
            case 0:
                ju8Var.a.n.setVisibility(8);
                return;
            default:
                ju8Var.a.h.setVisibility(8);
                return;
        }
    }
}
