package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oq5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final pq5 e;

    public oq5(pq5 pq5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = pq5Var;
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
        this.e.a.b.l = cm.U1(this.b, this.c, 1.0f);
        b15 b15Var = this.e.a.b;
        float f = b15Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        b15Var.f = (f2 * i) + f;
        this.e.a.b.b();
        pq5 pq5Var = this.e;
        pq5Var.a(pq5Var.a.b.l);
        this.e.a.j(750L);
    }
}
