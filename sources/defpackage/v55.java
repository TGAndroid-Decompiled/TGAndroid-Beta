package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class v55 {
    public final d65 a;

    public v55(d65 d65Var) {
        this.a = d65Var;
    }

    public final void a() {
        int i;
        d65 d65Var = this.a;
        ArrayList arrayList = d65Var.c;
        ArrayList arrayList2 = d65Var.G;
        long j = d65Var.v;
        long j2 = d65.I;
        if (j != j2) {
            d65Var.v = j2;
            d65Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = yle.wm + ane.b;
        if (d65Var.u != j3) {
            d65Var.u = j3;
            i |= 16;
        }
        Iterator it = d65Var.n.iterator();
        while (it.hasNext()) {
            if (((ch9) it.next()).f0()) {
                d65Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (uvg.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                b65 b65Var = (b65) arrayList2.get(i2);
                b65Var.a.a(b65Var.b.k());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            c65 c65Var = (c65) arrayList.get(i3);
            if (uvg.a(i, 32)) {
                t55 t55Var = c65Var.b;
                u65 u65Var = d65.H;
                if (!Objects.equals(t55Var.b, u65Var)) {
                    t55Var.b = u65Var;
                    t55Var.g(u65Var);
                }
            }
            if (uvg.a(i, 16)) {
                c65Var.b.updateColors();
            }
            c65Var.b.invalidateSelf();
            c65Var.a.invalidate();
            c65Var.h = true;
        }
        d65Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v55.b():void");
    }
}
