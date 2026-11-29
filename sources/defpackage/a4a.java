package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class a4a extends AnimatorListenerAdapter {
    public final boolean a;
    public final z3a b;
    public final boolean[] c;
    public final boolean d;
    public final z3a e;
    public final c4a f;

    public a4a(c4a c4aVar, boolean z, z3a z3aVar, boolean[] zArr, boolean z2, z3a z3aVar2) {
        this.f = c4aVar;
        this.a = z;
        this.b = z3aVar;
        this.c = zArr;
        this.d = z2;
        this.e = z3aVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        z3a z3aVar;
        c4a c4aVar = this.f;
        a46 a46Var = c4aVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        c4aVar.J = f;
        hm.V1(c4aVar.c, c4aVar.d, f, c4aVar.e);
        a46Var.invalidate();
        if (!z) {
            c4aVar.w.setAlpha(c4aVar.J);
        }
        if (c4aVar.J < 0.5f && !z && (z3aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                z3aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                c4aVar.a.b = false;
                c4aVar.Q.i0.invalidate();
            }
            op7.e().k(op7.k1, 4);
        }
        c4aVar.L = null;
        a46Var.invalidate();
        z3a z3aVar2 = this.e;
        if (z3aVar2 != null) {
            z3aVar2.run();
        }
    }
}
