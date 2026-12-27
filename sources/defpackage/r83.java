package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r83 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final u83 e;

    public r83(u83 u83Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = u83Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        u83 u83Var = this.e;
        u83Var.J = false;
        if (!this.a) {
            u83Var.d(this.b, this.c, this.d, true);
        }
    }
}
