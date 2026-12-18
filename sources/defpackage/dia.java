package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dia extends AnimatorListenerAdapter {
    public final boolean a;
    public final cia b;
    public final boolean[] c;
    public final boolean d;
    public final cia e;
    public final eia f;

    public dia(eia eiaVar, boolean z, cia ciaVar, boolean[] zArr, boolean z2, cia ciaVar2) {
        this.f = eiaVar;
        this.a = z;
        this.b = ciaVar;
        this.c = zArr;
        this.d = z2;
        this.e = ciaVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        cia ciaVar;
        eia eiaVar = this.f;
        la6 la6Var = eiaVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        eiaVar.M = f;
        cm.Z1(eiaVar.c, eiaVar.d, f, eiaVar.e);
        la6Var.invalidate();
        if (!z) {
            eiaVar.w.setAlpha(eiaVar.M);
        }
        if (eiaVar.M < 0.5f && !z && (ciaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                ciaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                eiaVar.a.b = false;
                eiaVar.T.l0.invalidate();
            }
            v18.e().k(v18.m1, 4);
        }
        eiaVar.O = null;
        la6Var.invalidate();
        cia ciaVar2 = this.e;
        if (ciaVar2 != null) {
            ciaVar2.run();
        }
    }
}
