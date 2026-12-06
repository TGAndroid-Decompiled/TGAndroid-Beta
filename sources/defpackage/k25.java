package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class k25 {
    public final t25 a;

    public k25(t25 t25Var) {
        this.a = t25Var;
    }

    public final void a() {
        int i;
        t25 t25Var = this.a;
        ArrayList arrayList = t25Var.c;
        ArrayList arrayList2 = t25Var.G;
        long j = t25Var.v;
        long j2 = t25.I;
        if (j != j2) {
            t25Var.v = j2;
            t25Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = svb.Cm + qwb.b;
        if (t25Var.u != j3) {
            t25Var.u = j3;
            i |= 16;
        }
        Iterator it = t25Var.n.iterator();
        while (it.hasNext()) {
            if (((ce9) it.next()).d0()) {
                t25Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (v1e.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                r25 r25Var = (r25) arrayList2.get(i2);
                r25Var.a.a(r25Var.b.i());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            s25 s25Var = (s25) arrayList.get(i3);
            if (v1e.a(i, 32)) {
                i25 i25Var = s25Var.b;
                k35 k35Var = t25.H;
                if (!Objects.equals(i25Var.b, k35Var)) {
                    i25Var.b = k35Var;
                    i25Var.g(k35Var);
                }
            }
            if (v1e.a(i, 16)) {
                s25Var.b.updateColors();
            }
            s25Var.b.invalidateSelf();
            s25Var.a.invalidate();
            s25Var.h = true;
        }
        t25Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k25.b():void");
    }
}
