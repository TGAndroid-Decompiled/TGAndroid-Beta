package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dh5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final eh5 e;

    public dh5(eh5 eh5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = eh5Var;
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
        this.e.a.b.l = hm.R1(this.b, this.c, 1.0f);
        au4 au4Var = this.e.a.b;
        float f = au4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        au4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        eh5 eh5Var = this.e;
        eh5Var.a(eh5Var.a.b.l);
        this.e.a.j(750L);
    }
}
