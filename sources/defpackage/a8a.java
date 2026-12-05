package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a8a extends AnimatorListenerAdapter {
    public final boolean a;
    public final z7a b;
    public final boolean[] c;
    public final boolean d;
    public final z7a e;
    public final c8a f;

    public a8a(c8a c8aVar, boolean z, z7a z7aVar, boolean[] zArr, boolean z2, z7a z7aVar2) {
        this.f = c8aVar;
        this.a = z;
        this.b = z7aVar;
        this.c = zArr;
        this.d = z2;
        this.e = z7aVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        z7a z7aVar;
        c8a c8aVar = this.f;
        k66 k66Var = c8aVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        c8aVar.J = f;
        pl.Y1(c8aVar.c, c8aVar.d, f, c8aVar.e);
        k66Var.invalidate();
        if (!z) {
            c8aVar.w.setAlpha(c8aVar.J);
        }
        if (c8aVar.J < 0.5f && !z && (z7aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                z7aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                c8aVar.a.b = false;
                c8aVar.Q.i0.invalidate();
            }
            rt7.e().k(rt7.m1, 4);
        }
        c8aVar.L = null;
        k66Var.invalidate();
        z7a z7aVar2 = this.e;
        if (z7aVar2 != null) {
            z7aVar2.run();
        }
    }
}
