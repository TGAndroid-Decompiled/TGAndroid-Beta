package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mu8 extends AnimatorListenerAdapter {
    public final byte a;
    public final nu8 b;

    public mu8(nu8 nu8Var, byte b) {
        this.a = b;
        this.b = nu8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nu8 nu8Var = this.b;
        switch (b) {
            case 0:
                nu8Var.a.n.setVisibility(8);
                return;
            default:
                nu8Var.a.h.setVisibility(8);
                return;
        }
    }
}
