package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fj5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final gj5 e;

    public fj5(gj5 gj5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = gj5Var;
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
        rv4 rv4Var = this.e.a.b;
        float f = rv4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        rv4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        gj5 gj5Var = this.e;
        gj5Var.a(gj5Var.a.b.l);
        this.e.a.j(750L);
    }
}
