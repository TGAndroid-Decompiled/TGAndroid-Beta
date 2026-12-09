package defpackage;
public final class dec {
    public final mec a;
    public final pec b;

    public dec(pec pecVar, mec mecVar) {
        this.b = pecVar;
        this.a = mecVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        pec pecVar = this.b;
        fec fecVar = pecVar.n;
        if (z) {
            mf9 adapter = fecVar.getAdapter();
            mdb mdbVar = pecVar.w;
            if (adapter != mdbVar) {
                fecVar.setAdapter(mdbVar);
            } else {
                return;
            }
        } else {
            mf9 adapter2 = fecVar.getAdapter();
            oec oecVar = pecVar.s;
            if (adapter2 != oecVar) {
                fecVar.setAdapter(oecVar);
            } else {
                return;
            }
        }
        if (fecVar.getAdapter().b() > 0) {
            pecVar.r.h1(0, bm.M(58.0f) + (-fecVar.getPaddingTop()) + pecVar.F, false);
        }
    }
}
