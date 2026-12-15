package defpackage;

import android.content.Context;
public final class kpa extends osa {
    public final rsa H;

    public kpa(rsa rsaVar, Context context) {
        super(rsaVar, context, 0, true);
        this.H = rsaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        rsa rsaVar = this.H;
        lra R = rsaVar.R(9);
        if (R != null && R.n.getVisibility() == 0) {
            rsaVar.i0.f();
        }
        if (R != null) {
            gqa gqaVar = R.w;
            vfb vfbVar = this.s;
            if (vfbVar != null && (vfbVar.k() || (rsaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            gqaVar.e(z, true);
        }
    }
}
