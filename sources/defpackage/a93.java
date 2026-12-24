package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a93 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final d93 e;

    public a93(d93 d93Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = d93Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        d93 d93Var = this.e;
        d93Var.J = false;
        if (!this.a) {
            d93Var.d(this.b, this.c, this.d, true);
        }
    }
}
