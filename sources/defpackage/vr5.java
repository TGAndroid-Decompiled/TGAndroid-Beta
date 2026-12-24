package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class vr5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final wr5 e;

    public vr5(wr5 wr5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = wr5Var;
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
        this.e.a.b.l = cn.V1(this.b, this.c, 1.0f);
        g25 g25Var = this.e.a.b;
        float f = g25Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        g25Var.f = (f2 * i) + f;
        this.e.a.b.b();
        wr5 wr5Var = this.e;
        wr5Var.a(wr5Var.a.b.l);
        this.e.a.j(750L);
    }
}
