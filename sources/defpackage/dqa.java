package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class dqa extends xg9 {
    public final tpa a;
    public final upa b;
    public final tsa c;

    public dqa(tsa tsaVar, tpa tpaVar, upa upaVar) {
        this.c = tsaVar;
        this.a = tpaVar;
        this.b = upaVar;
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
        tsa tsaVar = this.c;
        isa[] isaVarArr = tsaVar.w1;
        upa upaVar = this.b;
        tpa tpaVar = this.a;
        tsaVar.A(tpaVar, (gg9) recyclerView, upaVar);
        if (i2 != 0 && ((i4 = tsaVar.n0[0].F) == 0 || i4 == 5)) {
            isaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = tpaVar.F) == 0 || tsa.m0(i3))) {
            tsa.q1(tpaVar, isaVarArr, true);
        }
        tpaVar.h.R0(true);
        if (tpaVar.G != null) {
            tpaVar.invalidate();
        }
    }
}
