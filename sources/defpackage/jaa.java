package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jaa extends AnimatorListenerAdapter {
    public final boolean a;
    public final iaa b;
    public final boolean[] c;
    public final boolean d;
    public final iaa e;
    public final laa f;

    public jaa(laa laaVar, boolean z, iaa iaaVar, boolean[] zArr, boolean z2, iaa iaaVar2) {
        this.f = laaVar;
        this.a = z;
        this.b = iaaVar;
        this.c = zArr;
        this.d = z2;
        this.e = iaaVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        iaa iaaVar;
        laa laaVar = this.f;
        v86 v86Var = laaVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        laaVar.J = f;
        bm.Z1(laaVar.c, laaVar.d, f, laaVar.e);
        v86Var.invalidate();
        if (!z) {
            laaVar.w.setAlpha(laaVar.J);
        }
        if (laaVar.J < 0.5f && !z && (iaaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                iaaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                laaVar.a.b = false;
                laaVar.Q.i0.invalidate();
            }
            uv7.e().k(uv7.m1, 4);
        }
        laaVar.L = null;
        v86Var.invalidate();
        iaa iaaVar2 = this.e;
        if (iaaVar2 != null) {
            iaaVar2.run();
        }
    }
}
