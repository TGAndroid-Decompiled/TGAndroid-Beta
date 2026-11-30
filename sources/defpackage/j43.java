package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class j43 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final m43 e;

    public j43(m43 m43Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = m43Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        m43 m43Var = this.e;
        m43Var.G = false;
        if (!this.a) {
            m43Var.d(this.b, this.c, this.d, true);
        }
    }
}
