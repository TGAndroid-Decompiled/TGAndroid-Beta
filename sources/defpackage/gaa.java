package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gaa extends AnimatorListenerAdapter {
    public final boolean a;
    public final faa b;
    public final boolean[] c;
    public final boolean d;
    public final faa e;
    public final iaa f;

    public gaa(iaa iaaVar, boolean z, faa faaVar, boolean[] zArr, boolean z2, faa faaVar2) {
        this.f = iaaVar;
        this.a = z;
        this.b = faaVar;
        this.c = zArr;
        this.d = z2;
        this.e = faaVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        faa faaVar;
        iaa iaaVar = this.f;
        s86 s86Var = iaaVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        iaaVar.J = f;
        bm.Z1(iaaVar.c, iaaVar.d, f, iaaVar.e);
        s86Var.invalidate();
        if (!z) {
            iaaVar.w.setAlpha(iaaVar.J);
        }
        if (iaaVar.J < 0.5f && !z && (faaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                faaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                iaaVar.a.b = false;
                iaaVar.Q.i0.invalidate();
            }
            rv7.e().k(rv7.m1, 4);
        }
        iaaVar.L = null;
        s86Var.invalidate();
        faa faaVar2 = this.e;
        if (faaVar2 != null) {
            faaVar2.run();
        }
    }
}
