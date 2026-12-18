package defpackage;
public final class soc {
    public final bpc a;
    public final epc b;

    public soc(epc epcVar, bpc bpcVar) {
        this.b = epcVar;
        this.a = bpcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        epc epcVar = this.b;
        uoc uocVar = epcVar.n;
        if (z) {
            gn9 adapter = uocVar.getAdapter();
            smb smbVar = epcVar.w;
            if (adapter != smbVar) {
                uocVar.setAdapter(smbVar);
            } else {
                return;
            }
        } else {
            gn9 adapter2 = uocVar.getAdapter();
            dpc dpcVar = epcVar.s;
            if (adapter2 != dpcVar) {
                uocVar.setAdapter(dpcVar);
            } else {
                return;
            }
        }
        if (uocVar.getAdapter().b() > 0) {
            epcVar.r.h1(0, cm.M(58.0f) + (-uocVar.getPaddingTop()) + epcVar.I, false);
        }
    }
}
