package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lba extends AnimatorListenerAdapter {
    public final boolean a;
    public final kba b;
    public final boolean[] c;
    public final boolean d;
    public final kba e;
    public final mba f;

    public lba(mba mbaVar, boolean z, kba kbaVar, boolean[] zArr, boolean z2, kba kbaVar2) {
        this.f = mbaVar;
        this.a = z;
        this.b = kbaVar;
        this.c = zArr;
        this.d = z2;
        this.e = kbaVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        kba kbaVar;
        mba mbaVar = this.f;
        tx5 tx5Var = mbaVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        mbaVar.M = f;
        nm.a2(mbaVar.c, mbaVar.d, f, mbaVar.e);
        tx5Var.invalidate();
        if (!z) {
            mbaVar.w.setAlpha(mbaVar.M);
        }
        if (mbaVar.M < 0.5f && !z && (kbaVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                kbaVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                mbaVar.a.b = false;
                mbaVar.T.l0.invalidate();
            }
            ex7.e().k(ex7.m1, 4);
        }
        mbaVar.O = null;
        tx5Var.invalidate();
        kba kbaVar2 = this.e;
        if (kbaVar2 != null) {
            kbaVar2.run();
        }
    }
}
