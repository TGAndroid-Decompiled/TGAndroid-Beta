package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class haa extends AnimatorListenerAdapter {
    public final boolean a;
    public final gaa b;
    public final boolean[] c;
    public final boolean d;
    public final gaa e;
    public final jaa f;

    public haa(jaa jaaVar, boolean z, gaa gaaVar, boolean[] zArr, boolean z2, gaa gaaVar2) {
        this.f = jaaVar;
        this.a = z;
        this.b = gaaVar;
        this.c = zArr;
        this.d = z2;
        this.e = gaaVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        gaa gaaVar;
        jaa jaaVar = this.f;
        t86 t86Var = jaaVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        jaaVar.J = f;
        bm.Z1(jaaVar.c, jaaVar.d, f, jaaVar.e);
        t86Var.invalidate();
        if (!z) {
            jaaVar.w.setAlpha(jaaVar.J);
        }
        if (jaaVar.J < 0.5f && !z && (gaaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                gaaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                jaaVar.a.b = false;
                jaaVar.Q.i0.invalidate();
            }
            sv7.e().k(sv7.m1, 4);
        }
        jaaVar.L = null;
        t86Var.invalidate();
        gaa gaaVar2 = this.e;
        if (gaaVar2 != null) {
            gaaVar2.run();
        }
    }
}
