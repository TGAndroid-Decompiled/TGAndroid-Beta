package defpackage;

import android.content.Context;
public final class tsa extends hua {
    public final kua H;

    public tsa(kua kuaVar, Context context) {
        super(kuaVar, context, 0, false);
        this.H = kuaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        kua kuaVar = this.H;
        gta Q = kuaVar.Q(8);
        if (Q != null) {
            dsa dsaVar = Q.r;
            rhb rhbVar = this.s;
            if (rhbVar != null && (rhbVar.k() || (kuaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            dsaVar.e(z, true);
        }
    }
}
