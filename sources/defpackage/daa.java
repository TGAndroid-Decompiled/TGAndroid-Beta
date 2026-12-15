package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class daa extends AnimatorListenerAdapter {
    public final boolean a;
    public final caa b;
    public final boolean[] c;
    public final boolean d;
    public final caa e;
    public final faa f;

    public daa(faa faaVar, boolean z, caa caaVar, boolean[] zArr, boolean z2, caa caaVar2) {
        this.f = faaVar;
        this.a = z;
        this.b = caaVar;
        this.c = zArr;
        this.d = z2;
        this.e = caaVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        caa caaVar;
        faa faaVar = this.f;
        q86 q86Var = faaVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        faaVar.J = f;
        bm.Z1(faaVar.c, faaVar.d, f, faaVar.e);
        q86Var.invalidate();
        if (!z) {
            faaVar.w.setAlpha(faaVar.J);
        }
        if (faaVar.J < 0.5f && !z && (caaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                caaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                faaVar.a.b = false;
                faaVar.Q.i0.invalidate();
            }
            ov7.e().k(ov7.m1, 4);
        }
        faaVar.L = null;
        q86Var.invalidate();
        caa caaVar2 = this.e;
        if (caaVar2 != null) {
            caaVar2.run();
        }
    }
}
