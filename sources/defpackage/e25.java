package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class e25 {
    public final n25 a;

    public e25(n25 n25Var) {
        this.a = n25Var;
    }

    public final void a() {
        int i;
        n25 n25Var = this.a;
        ArrayList arrayList = n25Var.c;
        ArrayList arrayList2 = n25Var.G;
        long j = n25Var.v;
        long j2 = n25.I;
        if (j != j2) {
            n25Var.v = j2;
            n25Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = lvb.Em + jwb.b;
        if (n25Var.u != j3) {
            n25Var.u = j3;
            i |= 16;
        }
        Iterator it = n25Var.n.iterator();
        while (it.hasNext()) {
            if (((td9) it.next()).d0()) {
                n25Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (q1e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                l25 l25Var = (l25) arrayList2.get(i2);
                l25Var.a.a(l25Var.b.g());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            m25 m25Var = (m25) arrayList.get(i3);
            if (q1e.a(i, 32)) {
                c25 c25Var = m25Var.b;
                e35 e35Var = n25.H;
                if (!Objects.equals(c25Var.b, e35Var)) {
                    c25Var.b = e35Var;
                    c25Var.g(e35Var);
                }
            }
            if (q1e.a(i, 16)) {
                m25Var.b.updateColors();
            }
            m25Var.b.invalidateSelf();
            m25Var.a.invalidate();
            m25Var.h = true;
        }
        n25Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e25.b():void");
    }
}
