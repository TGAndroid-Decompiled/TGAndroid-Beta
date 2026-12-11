package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ooa extends pf9 {
    public final eoa a;
    public final foa b;
    public final era c;

    public ooa(era eraVar, eoa eoaVar, foa foaVar) {
        this.c = eraVar;
        this.a = eoaVar;
        this.b = foaVar;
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
        era eraVar = this.c;
        tqa[] tqaVarArr = eraVar.w1;
        foa foaVar = this.b;
        eoa eoaVar = this.a;
        eraVar.A(eoaVar, (ye9) recyclerView, foaVar);
        if (i2 != 0 && ((i4 = eraVar.n0[0].F) == 0 || i4 == 5)) {
            tqaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = eoaVar.F) == 0 || era.m0(i3))) {
            era.q1(eoaVar, tqaVarArr, true);
        }
        eoaVar.h.Q0(true);
        if (eoaVar.G != null) {
            eoaVar.invalidate();
        }
    }
}
