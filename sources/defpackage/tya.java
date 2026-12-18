package defpackage;

import android.content.Context;
public final class tya extends j0b {
    public final m0b K;

    public tya(m0b m0bVar, Context context) {
        super(m0bVar, context, 0, false);
        this.K = m0bVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        m0b m0bVar = this.K;
        hza P = m0bVar.P(8);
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
