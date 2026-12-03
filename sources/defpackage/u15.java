package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class u15 {
    public final d25 a;

    public u15(d25 d25Var) {
        this.a = d25Var;
    }

    public final void a() {
        int i;
        d25 d25Var = this.a;
        ArrayList arrayList = d25Var.c;
        ArrayList arrayList2 = d25Var.G;
        long j = d25Var.v;
        long j2 = d25.I;
        if (j != j2) {
            d25Var.v = j2;
            d25Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = wtb.Em + uub.b;
        if (d25Var.u != j3) {
            d25Var.u = j3;
            i |= 16;
        }
        Iterator it = d25Var.n.iterator();
        while (it.hasNext()) {
            if (((lc9) it.next()).d0()) {
                d25Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (a0e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                b25 b25Var = (b25) arrayList2.get(i2);
                b25Var.a.a(b25Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            c25 c25Var = (c25) arrayList.get(i3);
            if (a0e.a(i, 32)) {
                s15 s15Var = c25Var.b;
                u25 u25Var = d25.H;
                if (!Objects.equals(s15Var.b, u25Var)) {
                    s15Var.b = u25Var;
                    s15Var.g(u25Var);
                }
            }
            if (a0e.a(i, 16)) {
                c25Var.b.updateColors();
            }
            c25Var.b.invalidateSelf();
            c25Var.a.invalidate();
            c25Var.h = true;
        }
        d25Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u15.b():void");
    }
}
