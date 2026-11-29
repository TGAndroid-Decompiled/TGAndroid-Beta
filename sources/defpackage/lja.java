package defpackage;

import androidx.recyclerview.widget.RecyclerView;
public final class lja extends na9 {
    public final bja a;
    public final cja b;
    public final zla c;

    public lja(zla zlaVar, bja bjaVar, cja cjaVar) {
        this.c = zlaVar;
        this.a = bjaVar;
        this.b = cjaVar;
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
        zla zlaVar = this.c;
        ola[] olaVarArr = zlaVar.w1;
        cja cjaVar = this.b;
        bja bjaVar = this.a;
        zlaVar.z(bjaVar, (u99) recyclerView, cjaVar);
        if (i2 != 0 && ((i4 = zlaVar.n0[0].F) == 0 || i4 == 5)) {
            olaVarArr[0].a.isEmpty();
        }
        if (i2 != 0 && ((i3 = bjaVar.F) == 0 || zla.j0(i3))) {
            zla.m1(bjaVar, olaVarArr, true);
        }
        bjaVar.h.N0(true);
        if (bjaVar.G != null) {
            bjaVar.invalidate();
        }
    }
}
