package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class ema extends ed9 {
    public final ula a;
    public final vla b;
    public final toa c;

    public ema(toa toaVar, ula ulaVar, vla vlaVar) {
        this.c = toaVar;
        this.a = ulaVar;
        this.b = vlaVar;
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
        toa toaVar = this.c;
        ioa[] ioaVarArr = toaVar.w1;
        vla vlaVar = this.b;
        ula ulaVar = this.a;
        toaVar.z(ulaVar, (lc9) recyclerView, vlaVar);
        if (i2 != 0 && ((i4 = toaVar.n0[0].F) == 0 || i4 == 5)) {
            ioaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = ulaVar.F) == 0 || toa.j0(i3))) {
            toa.m1(ulaVar, ioaVarArr, true);
        }
        ulaVar.h.P0(true);
        if (ulaVar.G != null) {
            ulaVar.invalidate();
        }
    }
}
