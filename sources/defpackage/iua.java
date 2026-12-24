package defpackage;

import android.content.Context;
public final class iua extends hua {
    public final jua H;

    public iua(jua juaVar, Context context, int i) {
        super(juaVar.d, context, i, false);
        this.H = juaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        jua juaVar = this.H;
        kua kuaVar = juaVar.d;
        int i = juaVar.a;
        int[] iArr = kua.f2;
        gta Q = kuaVar.Q(i);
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
