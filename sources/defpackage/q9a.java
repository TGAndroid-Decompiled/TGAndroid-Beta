package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class q9a extends AnimatorListenerAdapter {
    public final boolean a;
    public final p9a b;
    public final boolean[] c;
    public final boolean d;
    public final p9a e;
    public final r9a f;

    public q9a(r9a r9aVar, boolean z, p9a p9aVar, boolean[] zArr, boolean z2, p9a p9aVar2) {
        this.f = r9aVar;
        this.a = z;
        this.b = p9aVar;
        this.c = zArr;
        this.d = z2;
        this.e = p9aVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        p9a p9aVar;
        r9a r9aVar = this.f;
        sx5 sx5Var = r9aVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        r9aVar.M = f;
        nm.a2(r9aVar.c, r9aVar.d, f, r9aVar.e);
        sx5Var.invalidate();
        if (!z) {
            r9aVar.w.setAlpha(r9aVar.M);
        }
        if (r9aVar.M < 0.5f && !z && (p9aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                p9aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                r9aVar.a.b = false;
                r9aVar.T.l0.invalidate();
            }
            yv7.e().k(yv7.m1, 4);
        }
        r9aVar.O = null;
        sx5Var.invalidate();
        p9a p9aVar2 = this.e;
        if (p9aVar2 != null) {
            p9aVar2.run();
        }
    }
}
