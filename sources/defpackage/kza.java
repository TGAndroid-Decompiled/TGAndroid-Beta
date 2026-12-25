package defpackage;

import android.content.Context;
public final class kza extends x0b {
    public final a1b K;

    public kza(a1b a1bVar, Context context) {
        super(a1bVar, context, 0, false);
        this.K = a1bVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        a1b a1bVar = this.K;
        wza Q = a1bVar.Q(8);
        if (Q != null) {
            uya uyaVar = Q.r;
            nob nobVar = this.s;
            if (nobVar != null && (nobVar.k() || (a1bVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            uyaVar.e(z, true);
        }
    }
}
