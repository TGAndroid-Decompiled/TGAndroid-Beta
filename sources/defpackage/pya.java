package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class pya extends lo9 {
    public final hya a;
    public final iya b;
    public final a1b c;

    public pya(a1b a1bVar, hya hyaVar, iya iyaVar) {
        this.c = a1bVar;
        this.a = hyaVar;
        this.b = iyaVar;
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
        a1b a1bVar = this.c;
        p0b[] p0bVarArr = a1bVar.i1;
        iya iyaVar = this.b;
        hya hyaVar = this.a;
        a1bVar.A(hyaVar, (un9) recyclerView, iyaVar);
        if (i2 != 0 && ((i4 = a1bVar.b0[0].y) == 0 || i4 == 5)) {
            p0bVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = hyaVar.y) == 0 || a1b.m0(i3))) {
            a1b.s1(hyaVar, p0bVarArr, true);
        }
        hyaVar.h.S0(true);
        if (hyaVar.H != null) {
            hyaVar.invalidate();
        }
    }
}
