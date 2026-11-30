package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class s3a extends AnimatorListenerAdapter {
    public final boolean a;
    public final r3a b;
    public final boolean[] c;
    public final boolean d;
    public final r3a e;
    public final u3a f;

    public s3a(u3a u3aVar, boolean z, r3a r3aVar, boolean[] zArr, boolean z2, r3a r3aVar2) {
        this.f = u3aVar;
        this.a = z;
        this.b = r3aVar;
        this.c = zArr;
        this.d = z2;
        this.e = r3aVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        r3a r3aVar;
        u3a u3aVar = this.f;
        f36 f36Var = u3aVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        u3aVar.J = f;
        gl.X1(u3aVar.c, u3aVar.d, f, u3aVar.e);
        f36Var.invalidate();
        if (!z) {
            u3aVar.w.setAlpha(u3aVar.J);
        }
        if (u3aVar.J < 0.5f && !z && (r3aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                r3aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                u3aVar.a.b = false;
                u3aVar.Q.i0.invalidate();
            }
            ep7.e().k(ep7.k1, 4);
        }
        u3aVar.L = null;
        f36Var.invalidate();
        r3a r3aVar2 = this.e;
        if (r3aVar2 != null) {
            r3aVar2.run();
        }
    }
}
