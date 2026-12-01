package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ji5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final ki5 e;

    public ji5(ki5 ki5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = ki5Var;
        this.a = fArr;
        this.b = f;
        this.c = f2;
        this.d = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        float[] fArr = this.a;
        fArr[0] = 1.0f;
        this.e.a.b.l = gl.S1(this.b, this.c, 1.0f);
        wu4 wu4Var = this.e.a.b;
        float f = wu4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        wu4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        ki5 ki5Var = this.e;
        ki5Var.a(ki5Var.a.b.l);
        this.e.a.j(750L);
    }
}
