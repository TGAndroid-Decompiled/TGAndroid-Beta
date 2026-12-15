package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tl5 extends AnimatorListenerAdapter {
    public final float[] a;
    public final float b;
    public final float c;
    public final boolean d;
    public final ul5 e;

    public tl5(ul5 ul5Var, float[] fArr, float f, float f2, boolean z) {
        this.e = ul5Var;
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
        this.e.a.b.l = bm.U1(this.b, this.c, 1.0f);
        ww4 ww4Var = this.e.a.b;
        float f = ww4Var.f;
        float f2 = (1.0f - fArr[0]) * 360.0f;
        if (this.d) {
            i = 1;
        } else {
            i = -1;
        }
        ww4Var.f = (f2 * i) + f;
        this.e.a.b.b();
        ul5 ul5Var = this.e;
        ul5Var.a(ul5Var.a.b.l);
        this.e.a.j(750L);
    }
}
