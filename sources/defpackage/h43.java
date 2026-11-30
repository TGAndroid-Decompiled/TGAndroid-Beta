package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h43 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final k43 e;

    public h43(k43 k43Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = k43Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        k43 k43Var = this.e;
        k43Var.G = false;
        if (!this.a) {
            k43Var.d(this.b, this.c, this.d, true);
        }
    }
}
