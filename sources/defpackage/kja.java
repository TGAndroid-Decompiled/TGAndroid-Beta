package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kja extends AnimatorListenerAdapter {
    public final boolean a;
    public final jja b;
    public final boolean[] c;
    public final boolean d;
    public final jja e;
    public final lja f;

    public kja(lja ljaVar, boolean z, jja jjaVar, boolean[] zArr, boolean z2, jja jjaVar2) {
        this.f = ljaVar;
        this.a = z;
        this.b = jjaVar;
        this.c = zArr;
        this.d = z2;
        this.e = jjaVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        jja jjaVar;
        lja ljaVar = this.f;
        af6 af6Var = ljaVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ljaVar.M = f;
        an.a2(ljaVar.c, ljaVar.d, f, ljaVar.e);
        af6Var.invalidate();
        if (!z) {
            ljaVar.w.setAlpha(ljaVar.M);
        }
        if (ljaVar.M < 0.5f && !z && (jjaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                jjaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                ljaVar.a.b = false;
                ljaVar.T.l0.invalidate();
            }
            e38.e().k(e38.m1, 4);
        }
        ljaVar.O = null;
        af6Var.invalidate();
        jja jjaVar2 = this.e;
        if (jjaVar2 != null) {
            jjaVar2.run();
        }
    }
}
