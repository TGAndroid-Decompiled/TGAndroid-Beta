package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class nla extends lc9 {
    public final dla a;
    public final ela b;
    public final coa c;

    public nla(coa coaVar, dla dlaVar, ela elaVar) {
        this.c = coaVar;
        this.a = dlaVar;
        this.b = elaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c.e1 = z;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        coa coaVar = this.c;
        rna[] rnaVarArr = coaVar.w1;
        ela elaVar = this.b;
        dla dlaVar = this.a;
        coaVar.z(dlaVar, (qb9) recyclerView, elaVar);
        if (i2 != 0 && ((i4 = coaVar.n0[0].F) == 0 || i4 == 5)) {
            rnaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = dlaVar.F) == 0 || coa.j0(i3))) {
            coa.m1(dlaVar, rnaVarArr, true);
        }
        dlaVar.h.P0(true);
        if (dlaVar.G != null) {
            dlaVar.invalidate();
        }
    }
}
