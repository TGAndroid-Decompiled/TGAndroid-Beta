package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class g9a extends AnimatorListenerAdapter {
    public final boolean a;
    public final f9a b;
    public final boolean[] c;
    public final boolean d;
    public final f9a e;
    public final i9a f;

    public g9a(i9a i9aVar, boolean z, f9a f9aVar, boolean[] zArr, boolean z2, f9a f9aVar2) {
        this.f = i9aVar;
        this.a = z;
        this.b = f9aVar;
        this.c = zArr;
        this.d = z2;
        this.e = f9aVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        f9a f9aVar;
        i9a i9aVar = this.f;
        i46 i46Var = i9aVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        i9aVar.J = f;
        bm.Z1(i9aVar.c, i9aVar.d, f, i9aVar.e);
        i46Var.invalidate();
        if (!z) {
            i9aVar.w.setAlpha(i9aVar.J);
        }
        if (i9aVar.J < 0.5f && !z && (f9aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                f9aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                i9aVar.a.b = false;
                i9aVar.Q.i0.invalidate();
            }
            dv7.e().k(dv7.m1, 4);
        }
        i9aVar.L = null;
        i46Var.invalidate();
        f9a f9aVar2 = this.e;
        if (f9aVar2 != null) {
            f9aVar2.run();
        }
    }
}
