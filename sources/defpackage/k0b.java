package defpackage;

import android.content.Context;
public final class k0b extends j0b {
    public final l0b K;

    public k0b(l0b l0bVar, Context context, int i) {
        super(l0bVar.d, context, i, false);
        this.K = l0bVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        l0b l0bVar = this.K;
        m0b m0bVar = l0bVar.d;
        int i = l0bVar.a;
        int[] iArr = m0b.h2;
        hza P = m0bVar.P(i);
        if (P != null) {
            dya dyaVar = P.r;
            onb onbVar = this.s;
            if (onbVar != null && (onbVar.k() || (m0bVar.e0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            dyaVar.e(z, true);
        }
    }
}
