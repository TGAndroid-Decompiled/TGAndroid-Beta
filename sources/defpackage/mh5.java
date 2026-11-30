package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mh5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final nh5 e;

    public mh5(nh5 nh5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = nh5Var;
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
        this.e.a.b.l = hl.S1(this.b, this.c, 1.0f);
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
        nh5 nh5Var = this.e;
        nh5Var.a(nh5Var.a.b.l);
        this.e.a.j(750L);
    }
}
