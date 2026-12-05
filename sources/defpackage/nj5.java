package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nj5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final oj5 e;

    public nj5(oj5 oj5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = oj5Var;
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
        this.e.a.b.l = pl.T1(this.b, this.c, 1.0f);
        zv4 zv4Var = this.e.a.b;
        float f = zv4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        zv4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        oj5 oj5Var = this.e;
        oj5Var.a(oj5Var.a.b.l);
        this.e.a.j(750L);
    }
}
