package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class jz4 {
    public final sz4 a;

    public jz4(sz4 sz4Var) {
        this.a = sz4Var;
    }

    public final void a() {
        int i;
        sz4 sz4Var = this.a;
        ArrayList arrayList = sz4Var.c;
        ArrayList arrayList2 = sz4Var.E;
        long j = sz4Var.t;
        long j2 = sz4.G;
        if (j != j2) {
            sz4Var.t = j2;
            sz4Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = pqb.Em + nrb.b;
        if (sz4Var.s != j3) {
            sz4Var.s = j3;
            i |= 16;
        }
        Iterator it = sz4Var.n.iterator();
        while (it.hasNext()) {
            if (((l99) it.next()).d0()) {
                sz4Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (svd.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                qz4 qz4Var = (qz4) arrayList2.get(i2);
                qz4Var.a.a(qz4Var.b.h());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            rz4 rz4Var = (rz4) arrayList.get(i3);
            if (svd.a(i, 32)) {
                hz4 hz4Var = rz4Var.b;
                i05 i05Var = sz4.F;
                if (!Objects.equals(hz4Var.b, i05Var)) {
                    hz4Var.b = i05Var;
                    hz4Var.g(i05Var);
                }
            }
            if (svd.a(i, 16)) {
                rz4Var.b.updateColors();
            }
            rz4Var.b.invalidateSelf();
            rz4Var.a.invalidate();
            rz4Var.h = true;
        }
        sz4Var.u |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jz4.b():void");
    }
}
