package defpackage;

import android.content.Context;
public final class ila extends vma {
    public final yma H;

    public ila(yma ymaVar, Context context) {
        super(ymaVar, context, 0, false);
        this.H = ymaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        yma ymaVar = this.H;
        tla P = ymaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            ymaVar.g0.f();
        }
        if (P != null) {
            pka pkaVar = P.w;
            s9b s9bVar = this.s;
            if (s9bVar != null && (s9bVar.k() || (ymaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            pkaVar.e(z, true);
        }
    }
}
