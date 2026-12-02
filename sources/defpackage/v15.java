package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class v15 {
    public final e25 a;

    public v15(e25 e25Var) {
        this.a = e25Var;
    }

    public final void a() {
        int i;
        e25 e25Var = this.a;
        ArrayList arrayList = e25Var.c;
        ArrayList arrayList2 = e25Var.G;
        long j = e25Var.v;
        long j2 = e25.I;
        if (j != j2) {
            e25Var.v = j2;
            e25Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = xtb.Em + vub.b;
        if (e25Var.u != j3) {
            e25Var.u = j3;
            i |= 16;
        }
        Iterator it = e25Var.n.iterator();
        while (it.hasNext()) {
            if (((mc9) it.next()).d0()) {
                e25Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (b0e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                c25 c25Var = (c25) arrayList2.get(i2);
                c25Var.a.a(c25Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            d25 d25Var = (d25) arrayList.get(i3);
            if (b0e.a(i, 32)) {
                t15 t15Var = d25Var.b;
                v25 v25Var = e25.H;
                if (!Objects.equals(t15Var.b, v25Var)) {
                    t15Var.b = v25Var;
                    t15Var.g(v25Var);
                }
            }
            if (b0e.a(i, 16)) {
                d25Var.b.updateColors();
            }
            d25Var.b.invalidateSelf();
            d25Var.a.invalidate();
            d25Var.h = true;
        }
        e25Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v15.b():void");
    }
}
