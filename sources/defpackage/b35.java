package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class b35 {
    public final j35 a;

    public b35(j35 j35Var) {
        this.a = j35Var;
    }

    public final void a() {
        int i;
        j35 j35Var = this.a;
        ArrayList arrayList = j35Var.c;
        ArrayList arrayList2 = j35Var.G;
        long j = j35Var.v;
        long j2 = j35.I;
        if (j != j2) {
            j35Var.v = j2;
            j35Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = ave.wm + bwe.b;
        if (j35Var.u != j3) {
            j35Var.u = j3;
            i |= 16;
        }
        Iterator it = j35Var.n.iterator();
        while (it.hasNext()) {
            if (((rb9) it.next()).f0()) {
                j35Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (o3h.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                h35 h35Var = (h35) arrayList2.get(i2);
                h35Var.a.a(h35Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            i35 i35Var = (i35) arrayList.get(i3);
            if (o3h.a(i, 32)) {
                z25 z25Var = i35Var.b;
                a45 a45Var = j35.H;
                if (!Objects.equals(z25Var.b, a45Var)) {
                    z25Var.b = a45Var;
                    z25Var.g(a45Var);
                }
            }
            if (o3h.a(i, 16)) {
                i35Var.b.updateColors();
            }
            i35Var.b.invalidateSelf();
            i35Var.a.invalidate();
            i35Var.h = true;
        }
        j35Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b35.b():void");
    }
}
