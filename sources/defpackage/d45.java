package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class d45 {
    public final l45 a;

    public d45(l45 l45Var) {
        this.a = l45Var;
    }

    public final void a() {
        int i;
        l45 l45Var = this.a;
        ArrayList arrayList = l45Var.c;
        ArrayList arrayList2 = l45Var.G;
        long j = l45Var.v;
        long j2 = l45.I;
        if (j != j2) {
            l45Var.v = j2;
            l45Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = cyb.wm + ezb.b;
        if (l45Var.u != j3) {
            l45Var.u = j3;
            i |= 16;
        }
        Iterator it = l45Var.n.iterator();
        while (it.hasNext()) {
            if (((dg9) it.next()).e0()) {
                l45Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (j4e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                j45 j45Var = (j45) arrayList2.get(i2);
                j45Var.a.a(j45Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            k45 k45Var = (k45) arrayList.get(i3);
            if (j4e.a(i, 32)) {
                b45 b45Var = k45Var.b;
                c55 c55Var = l45.H;
                if (!Objects.equals(b45Var.b, c55Var)) {
                    b45Var.b = c55Var;
                    b45Var.g(c55Var);
                }
            }
            if (j4e.a(i, 16)) {
                k45Var.b.updateColors();
            }
            k45Var.b.invalidateSelf();
            k45Var.a.invalidate();
            k45Var.h = true;
        }
        l45Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d45.b():void");
    }
}
