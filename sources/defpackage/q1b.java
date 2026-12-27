package defpackage;

import android.content.Context;
public final class q1b extends p1b {
    public final r1b K;

    public q1b(r1b r1bVar, Context context, int i) {
        super(r1bVar.d, context, i, false);
        this.K = r1bVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        r1b r1bVar = this.K;
        s1b s1bVar = r1bVar.d;
        int i = r1bVar.a;
        int[] iArr = s1b.i2;
        o0b Q = s1bVar.Q(i);
        if (Q != null) {
            lza lzaVar = Q.r;
            fpb fpbVar = this.s;
            if (fpbVar != null && (fpbVar.k() || (s1bVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            lzaVar.e(z, true);
        }
    }
}
