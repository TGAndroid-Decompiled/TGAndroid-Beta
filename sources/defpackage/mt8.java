package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mt8 extends AnimatorListenerAdapter {
    public final byte a;
    public final nt8 b;

    public mt8(nt8 nt8Var, byte b) {
        this.a = b;
        this.b = nt8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nt8 nt8Var = this.b;
        switch (b) {
            case 0:
                nt8Var.a.n.setVisibility(8);
                return;
            default:
                nt8Var.a.h.setVisibility(8);
                return;
        }
    }
}
