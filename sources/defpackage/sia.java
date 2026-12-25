package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sia extends AnimatorListenerAdapter {
    public final boolean a;
    public final ria b;
    public final boolean[] c;
    public final boolean d;
    public final ria e;
    public final tia f;

    public sia(tia tiaVar, boolean z, ria riaVar, boolean[] zArr, boolean z2, ria riaVar2) {
        this.f = tiaVar;
        this.a = z;
        this.b = riaVar;
        this.c = zArr;
        this.d = z2;
        this.e = riaVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        ria riaVar;
        tia tiaVar = this.f;
        ff6 ff6Var = tiaVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        tiaVar.M = f;
        cn.a2(tiaVar.c, tiaVar.d, f, tiaVar.e);
        ff6Var.invalidate();
        if (!z) {
            tiaVar.w.setAlpha(tiaVar.M);
        }
        if (tiaVar.M < 0.5f && !z && (riaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                riaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                tiaVar.a.b = false;
                tiaVar.T.l0.invalidate();
            }
            v28.e().k(v28.m1, 4);
        }
        tiaVar.O = null;
        ff6Var.invalidate();
        ria riaVar2 = this.e;
        if (riaVar2 != null) {
            riaVar2.run();
        }
    }
}
