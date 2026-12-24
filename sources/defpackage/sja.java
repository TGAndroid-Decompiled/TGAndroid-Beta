package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sja extends AnimatorListenerAdapter {
    public final boolean a;
    public final rja b;
    public final boolean[] c;
    public final boolean d;
    public final rja e;
    public final tja f;

    public sja(tja tjaVar, boolean z, rja rjaVar, boolean[] zArr, boolean z2, rja rjaVar2) {
        this.f = tjaVar;
        this.a = z;
        this.b = rjaVar;
        this.c = zArr;
        this.d = z2;
        this.e = rjaVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        rja rjaVar;
        tja tjaVar = this.f;
        if6 if6Var = tjaVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        tjaVar.M = f;
        cn.a2(tjaVar.c, tjaVar.d, f, tjaVar.e);
        if6Var.invalidate();
        if (!z) {
            tjaVar.w.setAlpha(tjaVar.M);
        }
        if (tjaVar.M < 0.5f && !z && (rjaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                rjaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                tjaVar.a.b = false;
                tjaVar.T.l0.invalidate();
            }
            j38.e().k(j38.m1, 4);
        }
        tjaVar.O = null;
        if6Var.invalidate();
        rja rjaVar2 = this.e;
        if (rjaVar2 != null) {
            rjaVar2.run();
        }
    }
}
