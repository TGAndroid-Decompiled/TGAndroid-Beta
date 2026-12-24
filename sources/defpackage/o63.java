package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o63 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final r63 e;

    public o63(r63 r63Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = r63Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        r63 r63Var = this.e;
        r63Var.G = false;
        if (!this.a) {
            r63Var.d(this.b, this.c, this.d, true);
        }
    }
}
