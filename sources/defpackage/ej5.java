package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ej5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final fj5 e;

    public ej5(fj5 fj5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = fj5Var;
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
        qv4 qv4Var = this.e.a.b;
        float f = qv4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        qv4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        fj5 fj5Var = this.e;
        fj5Var.a(fj5Var.a.b.l);
        this.e.a.j(750L);
    }
}
