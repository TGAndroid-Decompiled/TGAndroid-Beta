package defpackage;

import android.content.Context;
public final class rsa extends qsa {
    public final ssa H;

    public rsa(ssa ssaVar, Context context, int i) {
        super(ssaVar.e, context, i, false);
        this.H = ssaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        ssa ssaVar = this.H;
        tsa tsaVar = ssaVar.e;
        int i = ssaVar.a;
        int[] iArr = tsa.y2;
        nra R = tsaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            ssaVar.d.f();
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
