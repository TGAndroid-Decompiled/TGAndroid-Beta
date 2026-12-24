package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class eca extends AnimatorListenerAdapter {
    public final boolean a;
    public final dca b;
    public final boolean[] c;
    public final boolean d;
    public final dca e;
    public final fca f;

    public eca(fca fcaVar, boolean z, dca dcaVar, boolean[] zArr, boolean z2, dca dcaVar2) {
        this.f = fcaVar;
        this.a = z;
        this.b = dcaVar;
        this.c = zArr;
        this.d = z2;
        this.e = dcaVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        dca dcaVar;
        fca fcaVar = this.f;
        bm6 bm6Var = fcaVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        fcaVar.J = f;
        bm.a2(fcaVar.c, fcaVar.d, f, fcaVar.e);
        bm6Var.invalidate();
        if (!z) {
            fcaVar.w.setAlpha(fcaVar.J);
        }
        if (fcaVar.J < 0.5f && !z && (dcaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                dcaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                fcaVar.a.b = false;
                fcaVar.Q.i0.invalidate();
            }
            xw7.e().k(xw7.m1, 4);
        }
        fcaVar.L = null;
        bm6Var.invalidate();
        dca dcaVar2 = this.e;
        if (dcaVar2 != null) {
            dcaVar2.run();
        }
    }
}
