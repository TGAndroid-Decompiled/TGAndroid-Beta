package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class r6a extends AnimatorListenerAdapter {
    public final boolean a;
    public final q6a b;
    public final boolean[] c;
    public final boolean d;
    public final q6a e;
    public final t6a f;

    public r6a(t6a t6aVar, boolean z, q6a q6aVar, boolean[] zArr, boolean z2, q6a q6aVar2) {
        this.f = t6aVar;
        this.a = z;
        this.b = q6aVar;
        this.c = zArr;
        this.d = z2;
        this.e = q6aVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        q6a q6aVar;
        t6a t6aVar = this.f;
        z56 z56Var = t6aVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        t6aVar.J = f;
        ol.X1(t6aVar.c, t6aVar.d, f, t6aVar.e);
        z56Var.invalidate();
        if (!z) {
            t6aVar.w.setAlpha(t6aVar.J);
        }
        if (t6aVar.J < 0.5f && !z && (q6aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                q6aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                t6aVar.a.b = false;
                t6aVar.Q.i0.invalidate();
            }
            ds7.e().k(ds7.k1, 4);
        }
        t6aVar.L = null;
        z56Var.invalidate();
        q6a q6aVar2 = this.e;
        if (q6aVar2 != null) {
            q6aVar2.run();
        }
    }
}
