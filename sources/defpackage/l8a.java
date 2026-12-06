package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class l8a extends AnimatorListenerAdapter {
    public final boolean a;
    public final k8a b;
    public final boolean[] c;
    public final boolean d;
    public final k8a e;
    public final n8a f;

    public l8a(n8a n8aVar, boolean z, k8a k8aVar, boolean[] zArr, boolean z2, k8a k8aVar2) {
        this.f = n8aVar;
        this.a = z;
        this.b = k8aVar;
        this.c = zArr;
        this.d = z2;
        this.e = k8aVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        k8a k8aVar;
        n8a n8aVar = this.f;
        p66 p66Var = n8aVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        n8aVar.J = f;
        ul.Y1(n8aVar.c, n8aVar.d, f, n8aVar.e);
        p66Var.invalidate();
        if (!z) {
            n8aVar.w.setAlpha(n8aVar.J);
        }
        if (n8aVar.J < 0.5f && !z && (k8aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                k8aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                n8aVar.a.b = false;
                n8aVar.Q.i0.invalidate();
            }
            yt7.e().k(yt7.m1, 4);
        }
        n8aVar.L = null;
        p66Var.invalidate();
        k8a k8aVar2 = this.e;
        if (k8aVar2 != null) {
            k8aVar2.run();
        }
    }
}
