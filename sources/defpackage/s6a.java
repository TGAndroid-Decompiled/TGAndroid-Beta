package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s6a extends AnimatorListenerAdapter {
    public final boolean a;
    public final r6a b;
    public final boolean[] c;
    public final boolean d;
    public final r6a e;
    public final u6a f;

    public s6a(u6a u6aVar, boolean z, r6a r6aVar, boolean[] zArr, boolean z2, r6a r6aVar2) {
        this.f = u6aVar;
        this.a = z;
        this.b = r6aVar;
        this.c = zArr;
        this.d = z2;
        this.e = r6aVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        r6a r6aVar;
        u6a u6aVar = this.f;
        a66 a66Var = u6aVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        u6aVar.J = f;
        ol.X1(u6aVar.c, u6aVar.d, f, u6aVar.e);
        a66Var.invalidate();
        if (!z) {
            u6aVar.w.setAlpha(u6aVar.J);
        }
        if (u6aVar.J < 0.5f && !z && (r6aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                r6aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                u6aVar.a.b = false;
                u6aVar.Q.i0.invalidate();
            }
            es7.e().k(es7.k1, 4);
        }
        u6aVar.L = null;
        a66Var.invalidate();
        r6a r6aVar2 = this.e;
        if (r6aVar2 != null) {
            r6aVar2.run();
        }
    }
}
