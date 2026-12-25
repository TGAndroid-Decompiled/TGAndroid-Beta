package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class aa5 {
    public final ia5 a;

    public aa5(ia5 ia5Var) {
        this.a = ia5Var;
    }

    public final void a() {
        int i;
        ia5 ia5Var = this.a;
        ArrayList arrayList = ia5Var.c;
        ArrayList arrayList2 = ia5Var.G;
        long j = ia5Var.v;
        long j2 = ia5.I;
        if (j != j2) {
            ia5Var.v = j2;
            ia5Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = d7c.wm + f8c.b;
        if (ia5Var.u != j3) {
            ia5Var.u = j3;
            i |= 16;
        }
        Iterator it = ia5Var.n.iterator();
        while (it.hasNext()) {
            if (((un9) it.next()).f0()) {
                ia5Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (pge.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                ga5 ga5Var = (ga5) arrayList2.get(i2);
                ga5Var.a.a(ga5Var.b.i());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ha5 ha5Var = (ha5) arrayList.get(i3);
            if (pge.a(i, 32)) {
                y95 y95Var = ha5Var.b;
                za5 za5Var = ia5.H;
                if (!Objects.equals(y95Var.b, za5Var)) {
                    y95Var.b = za5Var;
                    y95Var.g(za5Var);
                }
            }
            if (pge.a(i, 16)) {
                ha5Var.b.updateColors();
            }
            ha5Var.b.invalidateSelf();
            ha5Var.a.invalidate();
            ha5Var.h = true;
        }
        ia5Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa5.b():void");
    }
}
