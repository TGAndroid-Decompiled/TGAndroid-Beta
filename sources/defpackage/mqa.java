package defpackage;

import android.content.Context;
public final class mqa extends lqa {
    public final nqa H;

    public mqa(nqa nqaVar, Context context, int i) {
        super(nqaVar.e, context, i, false);
        this.H = nqaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        nqa nqaVar = this.H;
        oqa oqaVar = nqaVar.e;
        int i = nqaVar.a;
        int[] iArr = oqa.y2;
        jpa R = oqaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            nqaVar.d.f();
        }
        if (R != null) {
            foa foaVar = R.w;
            odb odbVar = this.s;
            if (odbVar != null && (odbVar.k() || (oqaVar.f0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            foaVar.e(z, true);
        }
    }
}
