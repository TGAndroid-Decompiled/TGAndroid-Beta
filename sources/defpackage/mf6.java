package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mf6 extends AnimatorListenerAdapter {
    public final byte a;
    public final nf6 b;
    public final of6 c;

    public mf6(of6 of6Var, nf6 nf6Var, byte b) {
        this.a = b;
        this.c = of6Var;
        this.b = nf6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        of6 of6Var = this.c;
        nf6 nf6Var = this.b;
        switch (b) {
            case 0:
                nf6Var.f = null;
                of6Var.a();
                return;
            default:
                nf6Var.f = null;
                of6Var.a();
                return;
        }
    }
}
