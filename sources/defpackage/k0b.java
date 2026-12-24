package defpackage;

import android.content.Context;
public final class k0b extends x1b {
    public final a2b K;

    public k0b(a2b a2bVar, Context context) {
        super(a2bVar, context, 0, false);
        this.K = a2bVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        a2b a2bVar = this.K;
        w0b Q = a2bVar.Q(8);
        if (Q != null) {
            uza uzaVar = Q.r;
            mpb mpbVar = this.s;
            if (mpbVar != null && (mpbVar.k() || (a2bVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            uzaVar.e(z, true);
        }
    }
}
