package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hm5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final im5 e;

    public hm5(im5 im5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = im5Var;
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
        this.e.a.b.l = bm.V1(this.b, this.c, 1.0f);
        ex4 ex4Var = this.e.a.b;
        float f = ex4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        ex4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        im5 im5Var = this.e;
        im5Var.a(im5Var.a.b.l);
        this.e.a.j(750L);
    }
}
