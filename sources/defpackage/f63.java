package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f63 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final i63 e;

    public f63(i63 i63Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = i63Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        i63 i63Var = this.e;
        i63Var.G = false;
        if (!this.a) {
            i63Var.d(this.b, this.c, this.d, true);
        }
    }
}
