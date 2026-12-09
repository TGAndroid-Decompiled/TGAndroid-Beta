package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class voa extends yf9 {
    public final loa a;
    public final moa b;
    public final kra c;

    public voa(kra kraVar, loa loaVar, moa moaVar) {
        this.c = kraVar;
        this.a = loaVar;
        this.b = moaVar;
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
        kra kraVar = this.c;
        zqa[] zqaVarArr = kraVar.w1;
        moa moaVar = this.b;
        loa loaVar = this.a;
        kraVar.A(loaVar, (hf9) recyclerView, moaVar);
        if (i2 != 0 && ((i4 = kraVar.n0[0].F) == 0 || i4 == 5)) {
            zqaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = loaVar.F) == 0 || kra.m0(i3))) {
            kra.q1(loaVar, zqaVarArr, true);
        }
        loaVar.h.Q0(true);
        if (loaVar.G != null) {
            loaVar.invalidate();
        }
    }
}
