package defpackage;

import android.content.Context;
public final class jka extends wla {
    public final zla H;

    public jka(zla zlaVar, Context context) {
        super(zlaVar, context, 0, false);
        this.H = zlaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        zla zlaVar = this.H;
        uka P = zlaVar.P(8);
        if (P != null && P.n.getVisibility() == 0) {
            zlaVar.g0.f();
        }
        if (P != null) {
            qja qjaVar = P.w;
            s8b s8bVar = this.s;
            if (s8bVar != null && (s8bVar.k() || (zlaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            qjaVar.e(z, true);
        }
    }
}
