package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qa6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ra6 b;
    public final sa6 c;

    public qa6(sa6 sa6Var, ra6 ra6Var, byte b) {
        this.a = b;
        this.c = sa6Var;
        this.b = ra6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sa6 sa6Var = this.c;
        ra6 ra6Var = this.b;
        switch (b) {
            case 0:
                ra6Var.f = null;
                sa6Var.a();
                return;
            default:
                ra6Var.f = null;
                sa6Var.a();
                return;
        }
    }
}
