package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mr5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final nr5 e;

    public mr5(nr5 nr5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = nr5Var;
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
        this.e.a.b.l = an.V1(this.b, this.c, 1.0f);
        a25 a25Var = this.e.a.b;
        float f = a25Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        a25Var.f = (f2 * i) + f;
        this.e.a.b.b();
        nr5 nr5Var = this.e;
        nr5Var.a(nr5Var.a.b.l);
        this.e.a.j(750L);
    }
}
