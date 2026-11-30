package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class e05 {
    public final n05 a;

    public e05(n05 n05Var) {
        this.a = n05Var;
    }

    public final void a() {
        int i;
        n05 n05Var = this.a;
        ArrayList arrayList = n05Var.c;
        ArrayList arrayList2 = n05Var.E;
        long j = n05Var.t;
        long j2 = n05.G;
        if (j != j2) {
            n05Var.t = j2;
            n05Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = xrb.Em + vsb.b;
        if (n05Var.s != j3) {
            n05Var.s = j3;
            i |= 16;
        }
        Iterator it = n05Var.n.iterator();
        while (it.hasNext()) {
            if (((ra9) it.next()).d0()) {
                n05Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (uxd.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                l05 l05Var = (l05) arrayList2.get(i2);
                l05Var.a.a(l05Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            m05 m05Var = (m05) arrayList.get(i3);
            if (uxd.a(i, 32)) {
                c05 c05Var = m05Var.b;
                d15 d15Var = n05.F;
                if (!Objects.equals(c05Var.b, d15Var)) {
                    c05Var.b = d15Var;
                    c05Var.g(d15Var);
                }
            }
            if (uxd.a(i, 16)) {
                m05Var.b.updateColors();
            }
            m05Var.b.invalidateSelf();
            m05Var.a.invalidate();
            m05Var.h = true;
        }
        n05Var.u |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e05.b():void");
    }
}
