package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jy0 extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final ox0 c;
    public final ty0 d;

    public jy0(ty0 ty0Var, int i, int i2, ox0 ox0Var) {
        this.d = ty0Var;
        this.a = i;
        this.b = i2;
        this.c = ox0Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = lq2.f(1.0f, this.a, this.b);
        ty0 ty0Var = this.d;
        ty0Var.V = f;
        ty0Var.h();
        sy0 sy0Var = ty0Var.f;
        sy0Var.invalidate();
        qy0 qy0Var = ty0Var.b0;
        qy0Var.setBackgroundColor(ty0Var.V);
        ox0 ox0Var = this.c;
        ox0Var.b(qy0Var, 1.0f);
        ty0Var.a = ox0Var.a(j6c.rj);
        sy0Var.invalidate();
    }
}
