package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class f53 extends AnimatorListenerAdapter {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final i53 e;

    public f53(i53 i53Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.e = i53Var;
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        i53 i53Var = this.e;
        i53Var.G = false;
        if (!this.a) {
            i53Var.d(this.b, this.c, this.d, true);
        }
    }
}
