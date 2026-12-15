package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class aqa extends ug9 {
    public final qpa a;
    public final rpa b;
    public final qsa c;

    public aqa(qsa qsaVar, qpa qpaVar, rpa rpaVar) {
        this.c = qsaVar;
        this.a = qpaVar;
        this.b = rpaVar;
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
        qsa qsaVar = this.c;
        fsa[] fsaVarArr = qsaVar.w1;
        rpa rpaVar = this.b;
        qpa qpaVar = this.a;
        qsaVar.A(qpaVar, (dg9) recyclerView, rpaVar);
        if (i2 != 0 && ((i4 = qsaVar.n0[0].F) == 0 || i4 == 5)) {
            fsaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = qpaVar.F) == 0 || qsa.m0(i3))) {
            qsa.q1(qpaVar, fsaVarArr, true);
        }
        qpaVar.h.R0(true);
        if (qpaVar.G != null) {
            qpaVar.invalidate();
        }
    }
}
