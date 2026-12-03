package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class gma extends fd9 {
    public final wla a;
    public final xla b;
    public final uoa c;

    public gma(uoa uoaVar, wla wlaVar, xla xlaVar) {
        this.c = uoaVar;
        this.a = wlaVar;
        this.b = xlaVar;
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
        uoa uoaVar = this.c;
        joa[] joaVarArr = uoaVar.w1;
        xla xlaVar = this.b;
        wla wlaVar = this.a;
        uoaVar.A(wlaVar, (mc9) recyclerView, xlaVar);
        if (i2 != 0 && ((i4 = uoaVar.n0[0].F) == 0 || i4 == 5)) {
            joaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = wlaVar.F) == 0 || uoa.m0(i3))) {
            uoa.q1(wlaVar, joaVarArr, true);
        }
        wlaVar.h.P0(true);
        if (wlaVar.G != null) {
            wlaVar.invalidate();
        }
    }
}
