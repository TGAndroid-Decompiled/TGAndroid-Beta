package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class b8 extends AnimatorListenerAdapter {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final c8 e;

    public b8(c8 c8Var, boolean z, int i, int i2, int i3) {
        this.e = c8Var;
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        if (this.a) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        int i = this.b;
        int i2 = this.c;
        int f2 = or2.f(f, i, i2);
        c8 c8Var = this.e;
        c8Var.setTextColor(f2);
        c8Var.setIconColor(or2.f(f, this.d, i2));
    }
}
