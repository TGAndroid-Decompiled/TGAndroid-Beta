package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fa6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ga6 b;
    public final ha6 c;

    public fa6(ha6 ha6Var, ga6 ga6Var, byte b) {
        this.a = b;
        this.c = ha6Var;
        this.b = ga6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ha6 ha6Var = this.c;
        ga6 ga6Var = this.b;
        switch (b) {
            case 0:
                ga6Var.f = null;
                ha6Var.a();
                return;
            default:
                ga6Var.f = null;
                ha6Var.a();
                return;
        }
    }
}
