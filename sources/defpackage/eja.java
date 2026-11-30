package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class eja extends da9 {
    public final uia a;
    public final via b;
    public final sla c;

    public eja(sla slaVar, uia uiaVar, via viaVar) {
        this.c = slaVar;
        this.a = uiaVar;
        this.b = viaVar;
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
        sla slaVar = this.c;
        hla[] hlaVarArr = slaVar.w1;
        via viaVar = this.b;
        uia uiaVar = this.a;
        slaVar.z(uiaVar, (l99) recyclerView, viaVar);
        if (i2 != 0 && ((i4 = slaVar.n0[0].F) == 0 || i4 == 5)) {
            hlaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = uiaVar.F) == 0 || sla.j0(i3))) {
            sla.m1(uiaVar, hlaVarArr, true);
        }
        uiaVar.h.O0(true);
        if (uiaVar.G != null) {
            uiaVar.invalidate();
        }
    }
}
