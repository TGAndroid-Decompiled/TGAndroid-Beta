package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b63 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final e63 e;

    public b63(e63 e63Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = e63Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        e63 e63Var = this.e;
        e63Var.G = false;
        if (!this.a) {
            e63Var.d(this.b, this.c, this.d, true);
        }
    }
}
