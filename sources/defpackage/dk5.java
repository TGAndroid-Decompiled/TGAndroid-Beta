package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final hk5 b;

    public dk5(hk5 hk5Var, byte b) {
        this.a = b;
        this.b = hk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hk5 hk5Var = this.b;
        switch (b) {
            case 0:
                hk5Var.d = null;
                sc5 sc5Var = new sc5(this, (byte) 10);
                hk5Var.e = sc5Var;
                pl.f3(sc5Var, hk5Var.w);
                return;
            default:
                hk5Var.setVisibility(4);
                hk5Var.c = null;
                hk5Var.d = null;
                return;
        }
    }
}
