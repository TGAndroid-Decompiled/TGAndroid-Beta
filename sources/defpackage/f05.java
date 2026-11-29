package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class f05 {
    public final o05 a;

    public f05(o05 o05Var) {
        this.a = o05Var;
    }

    public final void a() {
        int i;
        o05 o05Var = this.a;
        ArrayList arrayList = o05Var.c;
        ArrayList arrayList2 = o05Var.E;
        long j = o05Var.t;
        long j2 = o05.G;
        if (j != j2) {
            o05Var.t = j2;
            o05Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = brb.Em + asb.b;
        if (o05Var.s != j3) {
            o05Var.s = j3;
            i |= 16;
        }
        Iterator it = o05Var.n.iterator();
        while (it.hasNext()) {
            if (((u99) it.next()).d0()) {
                o05Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (nwd.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                m05 m05Var = (m05) arrayList2.get(i2);
                m05Var.a.a(m05Var.b.i());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            n05 n05Var = (n05) arrayList.get(i3);
            if (nwd.a(i, 32)) {
                d05 d05Var = n05Var.b;
                e15 e15Var = o05.F;
                if (!Objects.equals(d05Var.b, e15Var)) {
                    d05Var.b = e15Var;
                    d05Var.g(e15Var);
                }
            }
            if (nwd.a(i, 16)) {
                n05Var.b.updateColors();
            }
            n05Var.b.invalidateSelf();
            n05Var.a.invalidate();
            n05Var.h = true;
        }
        o05Var.u |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f05.b():void");
    }
}
