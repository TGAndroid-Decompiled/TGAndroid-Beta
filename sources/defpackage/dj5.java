package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dj5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final ej5 e;

    public dj5(ej5 ej5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = ej5Var;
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
        this.e.a.b.l = ol.S1(this.b, this.c, 1.0f);
        pv4 pv4Var = this.e.a.b;
        float f = pv4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        pv4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        ej5 ej5Var = this.e;
        ej5Var.a(ej5Var.a.b.l);
        this.e.a.j(750L);
    }
}
