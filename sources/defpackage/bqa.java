package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class bqa extends vg9 {
    public final rpa a;
    public final spa b;
    public final rsa c;

    public bqa(rsa rsaVar, rpa rpaVar, spa spaVar) {
        this.c = rsaVar;
        this.a = rpaVar;
        this.b = spaVar;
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
        rsa rsaVar = this.c;
        gsa[] gsaVarArr = rsaVar.w1;
        spa spaVar = this.b;
        rpa rpaVar = this.a;
        rsaVar.A(rpaVar, (eg9) recyclerView, spaVar);
        if (i2 != 0 && ((i4 = rsaVar.n0[0].F) == 0 || i4 == 5)) {
            gsaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = rpaVar.F) == 0 || rsa.m0(i3))) {
            rsa.q1(rpaVar, gsaVarArr, true);
        }
        rpaVar.h.R0(true);
        if (rpaVar.G != null) {
            rpaVar.invalidate();
        }
    }
}
