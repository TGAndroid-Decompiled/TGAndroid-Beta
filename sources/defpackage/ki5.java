package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ki5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final li5 e;

    public ki5(li5 li5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = li5Var;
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
        this.e.a.b.l = gl.S1(this.b, this.c, 1.0f);
        xu4 xu4Var = this.e.a.b;
        float f = xu4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        xu4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        li5 li5Var = this.e;
        li5Var.a(li5Var.a.b.l);
        this.e.a.j(750L);
    }
}
