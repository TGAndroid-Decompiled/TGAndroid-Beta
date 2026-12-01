package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class qla extends oc9 {
    public final gla a;
    public final hla b;
    public final eoa c;

    public qla(eoa eoaVar, gla glaVar, hla hlaVar) {
        this.c = eoaVar;
        this.a = glaVar;
        this.b = hlaVar;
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
        eoa eoaVar = this.c;
        tna[] tnaVarArr = eoaVar.w1;
        hla hlaVar = this.b;
        gla glaVar = this.a;
        eoaVar.z(glaVar, (tb9) recyclerView, hlaVar);
        if (i2 != 0 && ((i4 = eoaVar.n0[0].F) == 0 || i4 == 5)) {
            tnaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = glaVar.F) == 0 || eoa.j0(i3))) {
            eoa.m1(glaVar, tnaVarArr, true);
        }
        glaVar.h.P0(true);
        if (glaVar.G != null) {
            glaVar.invalidate();
        }
    }
}
