package defpackage;

import android.content.Context;
public final class c0b extends p1b {
    public final s1b K;

    public c0b(s1b s1bVar, Context context) {
        super(s1bVar, context, 0, false);
        this.K = s1bVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        s1b s1bVar = this.K;
        o0b Q = s1bVar.Q(8);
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
