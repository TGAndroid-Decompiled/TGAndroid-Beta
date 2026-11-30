package defpackage;

import android.content.Context;
public final class uja extends vma {
    public final yma H;

    public uja(yma ymaVar, Context context) {
        super(ymaVar, context, 0, true);
        this.H = ymaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        yma ymaVar = this.H;
        tla P = ymaVar.P(9);
        if (P != null && P.n.getVisibility() == 0) {
            ymaVar.i0.f();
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
