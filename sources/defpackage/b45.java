package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class b45 {
    public final j45 a;

    public b45(j45 j45Var) {
        this.a = j45Var;
    }

    public final void a() {
        int i;
        j45 j45Var = this.a;
        ArrayList arrayList = j45Var.c;
        ArrayList arrayList2 = j45Var.G;
        long j = j45Var.v;
        long j2 = j45.I;
        if (j != j2) {
            j45Var.v = j2;
            j45Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = vxb.wm + xyb.b;
        if (j45Var.u != j3) {
            j45Var.u = j3;
            i |= 16;
        }
        Iterator it = j45Var.n.iterator();
        while (it.hasNext()) {
            if (((ag9) it.next()).e0()) {
                j45Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (z3e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                h45 h45Var = (h45) arrayList2.get(i2);
                h45Var.a.a(h45Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            i45 i45Var = (i45) arrayList.get(i3);
            if (z3e.a(i, 32)) {
                z35 z35Var = i45Var.b;
                a55 a55Var = j45.H;
                if (!Objects.equals(z35Var.b, a55Var)) {
                    z35Var.b = a55Var;
                    z35Var.g(a55Var);
                }
            }
            if (z3e.a(i, 16)) {
                i45Var.b.updateColors();
            }
            i45Var.b.invalidateSelf();
            i45Var.a.invalidate();
            i45Var.h = true;
        }
        j45Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b45.b():void");
    }
}
