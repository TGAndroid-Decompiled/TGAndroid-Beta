package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class t63 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final w63 e;

    public t63(w63 w63Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = w63Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        w63 w63Var = this.e;
        w63Var.G = false;
        if (!this.a) {
            w63Var.d(this.b, this.c, this.d, true);
        }
    }
}
