package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class p45 {
    public final x45 a;

    public p45(x45 x45Var) {
        this.a = x45Var;
    }

    public final void a() {
        int i;
        x45 x45Var = this.a;
        ArrayList arrayList = x45Var.c;
        ArrayList arrayList2 = x45Var.G;
        long j = x45Var.v;
        long j2 = x45.I;
        if (j != j2) {
            x45Var.v = j2;
            x45Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = p0c.wm + r1c.b;
        if (x45Var.u != j3) {
            x45Var.u = j3;
            i |= 16;
        }
        Iterator it = x45Var.n.iterator();
        while (it.hasNext()) {
            if (((bi9) it.next()).f0()) {
                x45Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (q7e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                v45 v45Var = (v45) arrayList2.get(i2);
                v45Var.a.a(v45Var.b.i());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            w45 w45Var = (w45) arrayList.get(i3);
            if (q7e.a(i, 32)) {
                n45 n45Var = w45Var.b;
                o55 o55Var = x45.H;
                if (!Objects.equals(n45Var.b, o55Var)) {
                    n45Var.b = o55Var;
                    n45Var.g(o55Var);
                }
            }
            if (q7e.a(i, 16)) {
                w45Var.b.updateColors();
            }
            w45Var.b.invalidateSelf();
            w45Var.a.invalidate();
            w45Var.h = true;
        }
        x45Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p45.b():void");
    }
}
