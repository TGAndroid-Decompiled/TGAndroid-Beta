package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class c6a extends AnimatorListenerAdapter {
    public final boolean a;
    public final b6a b;
    public final boolean[] c;
    public final boolean d;
    public final b6a e;
    public final e6a f;

    public c6a(e6a e6aVar, boolean z, b6a b6aVar, boolean[] zArr, boolean z2, b6a b6aVar2) {
        this.f = e6aVar;
        this.a = z;
        this.b = b6aVar;
        this.c = zArr;
        this.d = z2;
        this.e = b6aVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        b6a b6aVar;
        e6a e6aVar = this.f;
        f56 f56Var = e6aVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        e6aVar.J = f;
        gl.X1(e6aVar.c, e6aVar.d, f, e6aVar.e);
        f56Var.invalidate();
        if (!z) {
            e6aVar.w.setAlpha(e6aVar.J);
        }
        if (e6aVar.J < 0.5f && !z && (b6aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                b6aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                e6aVar.a.b = false;
                e6aVar.Q.i0.invalidate();
            }
            or7.e().k(or7.k1, 4);
        }
        e6aVar.L = null;
        f56Var.invalidate();
        b6a b6aVar2 = this.e;
        if (b6aVar2 != null) {
            b6aVar2.run();
        }
    }
}
