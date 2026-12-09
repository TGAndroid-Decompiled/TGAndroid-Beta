package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h63 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final k63 e;

    public h63(k63 k63Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = k63Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        k63 k63Var = this.e;
        k63Var.G = false;
        if (!this.a) {
            k63Var.d(this.b, this.c, this.d, true);
        }
    }
}
