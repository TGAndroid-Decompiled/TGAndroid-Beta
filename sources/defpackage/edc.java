package defpackage;
public final class edc {
    public final ndc a;
    public final qdc b;

    public edc(qdc qdcVar, ndc ndcVar) {
        this.b = qdcVar;
        this.a = ndcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        qdc qdcVar = this.b;
        gdc gdcVar = qdcVar.n;
        if (z) {
            yd9 adapter = gdcVar.getAdapter();
            gcb gcbVar = qdcVar.w;
            if (adapter != gcbVar) {
                gdcVar.setAdapter(gcbVar);
            } else {
                return;
            }
        } else {
            yd9 adapter2 = gdcVar.getAdapter();
            pdc pdcVar = qdcVar.s;
            if (adapter2 != pdcVar) {
                gdcVar.setAdapter(pdcVar);
            } else {
                return;
            }
        }
        if (gdcVar.getAdapter().b() > 0) {
            qdcVar.r.h1(0, pl.M(58.0f) + (-gdcVar.getPaddingTop()) + qdcVar.F, false);
        }
    }
}
