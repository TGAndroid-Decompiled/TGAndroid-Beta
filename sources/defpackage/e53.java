package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class e53 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final h53 e;

    public e53(h53 h53Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = h53Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        h53 h53Var = this.e;
        h53Var.G = false;
        if (!this.a) {
            h53Var.d(this.b, this.c, this.d, true);
        }
    }
}
