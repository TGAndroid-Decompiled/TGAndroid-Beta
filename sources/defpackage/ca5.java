package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class ca5 {
    public final ka5 a;

    public ca5(ka5 ka5Var) {
        this.a = ka5Var;
    }

    public final void a() {
        int i;
        ka5 ka5Var = this.a;
        ArrayList arrayList = ka5Var.c;
        ArrayList arrayList2 = ka5Var.G;
        long j = ka5Var.v;
        long j2 = ka5.I;
        if (j != j2) {
            ka5Var.v = j2;
            ka5Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = l8c.wm + n9c.b;
        if (ka5Var.u != j3) {
            ka5Var.u = j3;
            i |= 16;
        }
        Iterator it = ka5Var.n.iterator();
        while (it.hasNext()) {
            if (((uo9) it.next()).f0()) {
                ka5Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (the.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                ia5 ia5Var = (ia5) arrayList2.get(i2);
                ia5Var.a.a(ia5Var.b.i());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ja5 ja5Var = (ja5) arrayList.get(i3);
            if (the.a(i, 32)) {
                aa5 aa5Var = ja5Var.b;
                bb5 bb5Var = ka5.H;
                if (!Objects.equals(aa5Var.b, bb5Var)) {
                    aa5Var.b = bb5Var;
                    aa5Var.g(bb5Var);
                }
            }
            if (the.a(i, 16)) {
                ja5Var.b.updateColors();
            }
            ja5Var.b.invalidateSelf();
            ja5Var.a.invalidate();
            ja5Var.h = true;
        }
        ka5Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca5.b():void");
    }
}
