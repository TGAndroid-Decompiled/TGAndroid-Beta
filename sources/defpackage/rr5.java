package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rr5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final sr5 e;

    public rr5(sr5 sr5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = sr5Var;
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
        e25 e25Var = this.e.a.b;
        float f = e25Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        e25Var.f = (f2 * i) + f;
        this.e.a.b.b();
        sr5 sr5Var = this.e;
        sr5Var.a(sr5Var.a.b.l);
        this.e.a.j(750L);
    }
}
