package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class fma extends fd9 {
    public final vla a;
    public final wla b;
    public final uoa c;

    public fma(uoa uoaVar, vla vlaVar, wla wlaVar) {
        this.c = uoaVar;
        this.a = vlaVar;
        this.b = wlaVar;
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
        wla wlaVar = this.b;
        vla vlaVar = this.a;
        uoaVar.z(vlaVar, (mc9) recyclerView, wlaVar);
        if (i2 != 0 && ((i4 = uoaVar.n0[0].F) == 0 || i4 == 5)) {
            joaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = vlaVar.F) == 0 || uoa.j0(i3))) {
            uoa.m1(vlaVar, joaVarArr, true);
        }
        vlaVar.h.P0(true);
        if (vlaVar.G != null) {
            vlaVar.invalidate();
        }
    }
}
