package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class t85 {
    public final b95 a;

    public t85(b95 b95Var) {
        this.a = b95Var;
    }

    public final void a() {
        int i;
        b95 b95Var = this.a;
        ArrayList arrayList = b95Var.c;
        ArrayList arrayList2 = b95Var.G;
        long j = b95Var.v;
        long j2 = b95.I;
        if (j != j2) {
            b95Var.v = j2;
            b95Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = j6c.wm + m7c.b;
        if (b95Var.u != j3) {
            b95Var.u = j3;
            i |= 16;
        }
        Iterator it = b95Var.n.iterator();
        while (it.hasNext()) {
            if (((bn9) it.next()).f0()) {
                b95Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (dfe.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                z85 z85Var = (z85) arrayList2.get(i2);
                z85Var.a.a(z85Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            a95 a95Var = (a95) arrayList.get(i3);
            if (dfe.a(i, 32)) {
                r85 r85Var = a95Var.b;
                s95 s95Var = b95.H;
                if (!Objects.equals(r85Var.b, s95Var)) {
                    r85Var.b = s95Var;
                    r85Var.g(s95Var);
                }
            }
            if (dfe.a(i, 16)) {
                a95Var.b.updateColors();
            }
            a95Var.b.invalidateSelf();
            a95Var.a.invalidate();
            a95Var.h = true;
        }
        b95Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t85.b():void");
    }
}
