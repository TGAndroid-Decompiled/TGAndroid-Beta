package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v53 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final y53 e;

    public v53(y53 y53Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = y53Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        y53 y53Var = this.e;
        y53Var.J = false;
        if (!this.a) {
            y53Var.d(this.b, this.c, this.d, true);
        }
    }
}
