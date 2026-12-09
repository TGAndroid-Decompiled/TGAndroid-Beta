package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class p35 {
    public final y35 a;

    public p35(y35 y35Var) {
        this.a = y35Var;
    }

    public final void a() {
        int i;
        y35 y35Var = this.a;
        ArrayList arrayList = y35Var.c;
        ArrayList arrayList2 = y35Var.G;
        long j = y35Var.v;
        long j2 = y35.I;
        if (j != j2) {
            y35Var.v = j2;
            y35Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = nwb.Cm + lxb.b;
        if (y35Var.u != j3) {
            y35Var.u = j3;
            i |= 16;
        }
        Iterator it = y35Var.n.iterator();
        while (it.hasNext()) {
            if (((hf9) it.next()).d0()) {
                y35Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (o2e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                w35 w35Var = (w35) arrayList2.get(i2);
                w35Var.a.a(w35Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            x35 x35Var = (x35) arrayList.get(i3);
            if (o2e.a(i, 32)) {
                n35 n35Var = x35Var.b;
                p45 p45Var = y35.H;
                if (!Objects.equals(n35Var.b, p45Var)) {
                    n35Var.b = p45Var;
                    n35Var.g(p45Var);
                }
            }
            if (o2e.a(i, 16)) {
                x35Var.b.updateColors();
            }
            x35Var.b.invalidateSelf();
            x35Var.a.invalidate();
            x35Var.h = true;
        }
        y35Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p35.b():void");
    }
}
