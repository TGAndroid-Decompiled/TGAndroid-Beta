package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class qla extends pc9 {
    public final gla a;
    public final hla b;
    public final foa c;

    public qla(foa foaVar, gla glaVar, hla hlaVar) {
        this.c = foaVar;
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
        foa foaVar = this.c;
        una[] unaVarArr = foaVar.w1;
        hla hlaVar = this.b;
        gla glaVar = this.a;
        foaVar.z(glaVar, (ub9) recyclerView, hlaVar);
        if (i2 != 0 && ((i4 = foaVar.n0[0].F) == 0 || i4 == 5)) {
            unaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = glaVar.F) == 0 || foa.j0(i3))) {
            foa.m1(glaVar, unaVarArr, true);
        }
        glaVar.h.P0(true);
        if (glaVar.G != null) {
            glaVar.invalidate();
        }
    }
}
