package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class a15 {
    public final j15 a;

    public a15(j15 j15Var) {
        this.a = j15Var;
    }

    public final void a() {
        int i;
        j15 j15Var = this.a;
        ArrayList arrayList = j15Var.c;
        ArrayList arrayList2 = j15Var.G;
        long j = j15Var.v;
        long j2 = j15.I;
        if (j != j2) {
            j15Var.v = j2;
            j15Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = zsb.Em + xtb.b;
        if (j15Var.u != j3) {
            j15Var.u = j3;
            i |= 16;
        }
        Iterator it = j15Var.n.iterator();
        while (it.hasNext()) {
            if (((qb9) it.next()).d0()) {
                j15Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (xyd.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                h15 h15Var = (h15) arrayList2.get(i2);
                h15Var.a.a(h15Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            i15 i15Var = (i15) arrayList.get(i3);
            if (xyd.a(i, 32)) {
                y05 y05Var = i15Var.b;
                a25 a25Var = j15.H;
                if (!Objects.equals(y05Var.b, a25Var)) {
                    y05Var.b = a25Var;
                    y05Var.g(a25Var);
                }
            }
            if (xyd.a(i, 16)) {
                i15Var.b.updateColors();
            }
            i15Var.b.invalidateSelf();
            i15Var.a.invalidate();
            i15Var.h = true;
        }
        j15Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a15.b():void");
    }
}
