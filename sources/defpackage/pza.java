package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class pza extends lp9 {
    public final hza a;
    public final iza b;
    public final a2b c;

    public pza(a2b a2bVar, hza hzaVar, iza izaVar) {
        this.c = a2bVar;
        this.a = hzaVar;
        this.b = izaVar;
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
        a2b a2bVar = this.c;
        p1b[] p1bVarArr = a2bVar.i1;
        iza izaVar = this.b;
        hza hzaVar = this.a;
        a2bVar.A(hzaVar, (uo9) recyclerView, izaVar);
        if (i2 != 0 && ((i4 = a2bVar.b0[0].y) == 0 || i4 == 5)) {
            p1bVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = hzaVar.y) == 0 || a2b.m0(i3))) {
            a2b.s1(hzaVar, p1bVarArr, true);
        }
        hzaVar.h.S0(true);
        if (hzaVar.H != null) {
            hzaVar.invalidate();
        }
    }
}
