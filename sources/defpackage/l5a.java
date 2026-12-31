package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l5a extends AnimatorListenerAdapter {
    public final boolean a;
    public final k5a b;
    public final boolean[] c;
    public final boolean d;
    public final k5a e;
    public final m5a f;

    public l5a(m5a m5aVar, boolean z, k5a k5aVar, boolean[] zArr, boolean z2, k5a k5aVar2) {
        this.f = m5aVar;
        this.a = z;
        this.b = k5aVar;
        this.c = zArr;
        this.d = z2;
        this.e = k5aVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        k5a k5aVar;
        m5a m5aVar = this.f;
        ju5 ju5Var = m5aVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        m5aVar.M = f;
        pm.a2(m5aVar.c, m5aVar.d, f, m5aVar.e);
        ju5Var.invalidate();
        if (!z) {
            m5aVar.w.setAlpha(m5aVar.M);
        }
        if (m5aVar.M < 0.5f && !z && (k5aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                k5aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                m5aVar.a.b = false;
                m5aVar.T.l0.invalidate();
            }
            ws7.e().k(ws7.m1, 4);
        }
        m5aVar.O = null;
        ju5Var.invalidate();
        k5a k5aVar2 = this.e;
        if (k5aVar2 != null) {
            k5aVar2.run();
        }
    }
}
