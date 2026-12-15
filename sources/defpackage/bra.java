package defpackage;

import android.content.Context;
public final class bra extends qsa {
    public final tsa H;

    public bra(tsa tsaVar, Context context) {
        super(tsaVar, context, 0, false);
        this.H = tsaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        tsa tsaVar = this.H;
        nra R = tsaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            tsaVar.g0.f();
        }
        if (R != null) {
            iqa iqaVar = R.w;
            xfb xfbVar = this.s;
            if (xfbVar != null && (xfbVar.k() || (tsaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            iqaVar.e(z, true);
        }
    }
}
