package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class e45 {
    public final m45 a;

    public e45(m45 m45Var) {
        this.a = m45Var;
    }

    public final void a() {
        int i;
        m45 m45Var = this.a;
        ArrayList arrayList = m45Var.c;
        ArrayList arrayList2 = m45Var.G;
        long j = m45Var.v;
        long j2 = m45.I;
        if (j != j2) {
            m45Var.v = j2;
            m45Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = eyb.wm + gzb.b;
        if (m45Var.u != j3) {
            m45Var.u = j3;
            i |= 16;
        }
        Iterator it = m45Var.n.iterator();
        while (it.hasNext()) {
            if (((eg9) it.next()).e0()) {
                m45Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (l4e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                k45 k45Var = (k45) arrayList2.get(i2);
                k45Var.a.a(k45Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            l45 l45Var = (l45) arrayList.get(i3);
            if (l4e.a(i, 32)) {
                c45 c45Var = l45Var.b;
                d55 d55Var = m45.H;
                if (!Objects.equals(c45Var.b, d55Var)) {
                    c45Var.b = d55Var;
                    c45Var.g(d55Var);
                }
            }
            if (l4e.a(i, 16)) {
                l45Var.b.updateColors();
            }
            l45Var.b.invalidateSelf();
            l45Var.a.invalidate();
            l45Var.h = true;
        }
        m45Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e45.b():void");
    }
}
