package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ga6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ha6 b;
    public final ia6 c;

    public ga6(ia6 ia6Var, ha6 ha6Var, byte b) {
        this.a = b;
        this.c = ia6Var;
        this.b = ha6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ia6 ia6Var = this.c;
        ha6 ha6Var = this.b;
        switch (b) {
            case 0:
                ha6Var.f = null;
                ia6Var.a();
                return;
            default:
                ha6Var.f = null;
                ia6Var.a();
                return;
        }
    }
}
