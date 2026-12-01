package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class b15 {
    public final k15 a;

    public b15(k15 k15Var) {
        this.a = k15Var;
    }

    public final void a() {
        int i;
        k15 k15Var = this.a;
        ArrayList arrayList = k15Var.c;
        ArrayList arrayList2 = k15Var.G;
        long j = k15Var.v;
        long j2 = k15.I;
        if (j != j2) {
            k15Var.v = j2;
            k15Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = ctb.Em + aub.b;
        if (k15Var.u != j3) {
            k15Var.u = j3;
            i |= 16;
        }
        Iterator it = k15Var.n.iterator();
        while (it.hasNext()) {
            if (((tb9) it.next()).d0()) {
                k15Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (azd.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                i15 i15Var = (i15) arrayList2.get(i2);
                i15Var.a.a(i15Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            j15 j15Var = (j15) arrayList.get(i3);
            if (azd.a(i, 32)) {
                z05 z05Var = j15Var.b;
                b25 b25Var = k15.H;
                if (!Objects.equals(z05Var.b, b25Var)) {
                    z05Var.b = b25Var;
                    z05Var.g(b25Var);
                }
            }
            if (azd.a(i, 16)) {
                j15Var.b.updateColors();
            }
            j15Var.b.invalidateSelf();
            j15Var.a.invalidate();
            j15Var.h = true;
        }
        k15Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b15.b():void");
    }
}
