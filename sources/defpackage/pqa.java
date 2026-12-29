package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class pqa extends sh9 {
    public final hqa a;
    public final iqa b;
    public final nsa c;

    public pqa(nsa nsaVar, hqa hqaVar, iqa iqaVar) {
        this.c = nsaVar;
        this.a = hqaVar;
        this.b = iqaVar;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.c.U0 = z;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        nsa nsaVar = this.c;
        dsa[] dsaVarArr = nsaVar.i1;
        iqa iqaVar = this.b;
        hqa hqaVar = this.a;
        nsaVar.A(hqaVar, (ch9) recyclerView, iqaVar);
        if (i2 != 0 && ((i4 = nsaVar.b0[0].y) == 0 || i4 == 5)) {
            dsaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = hqaVar.y) == 0 || nsa.n0(i3))) {
            nsa.t1(hqaVar, dsaVarArr, true);
        }
        hqaVar.h.S0(true);
        if (hqaVar.H != null) {
            hqaVar.invalidate();
        }
    }
}
