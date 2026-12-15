package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class g45 {
    public final o45 a;

    public g45(o45 o45Var) {
        this.a = o45Var;
    }

    public final void a() {
        int i;
        o45 o45Var = this.a;
        ArrayList arrayList = o45Var.c;
        ArrayList arrayList2 = o45Var.G;
        long j = o45Var.v;
        long j2 = o45.I;
        if (j != j2) {
            o45Var.v = j2;
            o45Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = gyb.wm + izb.b;
        if (o45Var.u != j3) {
            o45Var.u = j3;
            i |= 16;
        }
        Iterator it = o45Var.n.iterator();
        while (it.hasNext()) {
            if (((gg9) it.next()).e0()) {
                o45Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (n4e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                m45 m45Var = (m45) arrayList2.get(i2);
                m45Var.a.a(m45Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            n45 n45Var = (n45) arrayList.get(i3);
            if (n4e.a(i, 32)) {
                e45 e45Var = n45Var.b;
                f55 f55Var = o45.H;
                if (!Objects.equals(e45Var.b, f55Var)) {
                    e45Var.b = f55Var;
                    e45Var.g(f55Var);
                }
            }
            if (n4e.a(i, 16)) {
                n45Var.b.updateColors();
            }
            n45Var.b.invalidateSelf();
            n45Var.a.invalidate();
            n45Var.h = true;
        }
        o45Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g45.b():void");
    }
}
