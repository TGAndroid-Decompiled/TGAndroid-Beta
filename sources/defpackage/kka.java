package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class kka extends kb9 {
    public final aka a;
    public final bka b;
    public final yma c;

    public kka(yma ymaVar, aka akaVar, bka bkaVar) {
        this.c = ymaVar;
        this.a = akaVar;
        this.b = bkaVar;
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
        yma ymaVar = this.c;
        nma[] nmaVarArr = ymaVar.w1;
        bka bkaVar = this.b;
        aka akaVar = this.a;
        ymaVar.z(akaVar, (ra9) recyclerView, bkaVar);
        if (i2 != 0 && ((i4 = ymaVar.n0[0].F) == 0 || i4 == 5)) {
            nmaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = akaVar.F) == 0 || yma.j0(i3))) {
            yma.m1(akaVar, nmaVarArr, true);
        }
        akaVar.h.O0(true);
        if (akaVar.G != null) {
            akaVar.invalidate();
        }
    }
}
