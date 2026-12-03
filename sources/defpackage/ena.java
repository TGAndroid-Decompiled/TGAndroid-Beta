package defpackage;

import android.content.Context;
public final class ena extends roa {
    public final uoa H;

    public ena(uoa uoaVar, Context context) {
        super(uoaVar, context, 0, false);
        this.H = uoaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        uoa uoaVar = this.H;
        pna R = uoaVar.R(8);
        if (R != null && R.n.getVisibility() == 0) {
            uoaVar.g0.f();
        }
        if (R != null) {
            lma lmaVar = R.w;
            qbb qbbVar = this.s;
            if (qbbVar != null && (qbbVar.k() || (uoaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            lmaVar.e(z, true);
        }
    }
}
