package defpackage;

import j$.util.Objects;
import java.util.ArrayList;
import java.util.Iterator;
public final class u55 {
    public final c65 a;

    public u55(c65 c65Var) {
        this.a = c65Var;
    }

    public final void a() {
        int i;
        c65 c65Var = this.a;
        ArrayList arrayList = c65Var.c;
        ArrayList arrayList2 = c65Var.G;
        long j = c65Var.v;
        long j2 = c65.I;
        if (j != j2) {
            c65Var.v = j2;
            c65Var.f = true;
            i = 32;
        } else {
            i = 0;
        }
        long j3 = aje.wm + cke.b;
        if (c65Var.u != j3) {
            c65Var.u = j3;
            i |= 16;
        }
        Iterator it = c65Var.n.iterator();
        while (it.hasNext()) {
            if (((kf9) it.next()).f0()) {
                c65Var.i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (esg.a(i, 16)) {
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                a65 a65Var = (a65) arrayList2.get(i2);
                a65Var.a.a(a65Var.b.k());
            }
        }
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size2; i3++) {
            b65 b65Var = (b65) arrayList.get(i3);
            if (esg.a(i, 32)) {
                s55 s55Var = b65Var.b;
                t65 t65Var = c65.H;
                if (!Objects.equals(s55Var.b, t65Var)) {
                    s55Var.b = t65Var;
                    s55Var.g(t65Var);
                }
            }
            if (esg.a(i, 16)) {
                b65Var.b.updateColors();
            }
            b65Var.b.invalidateSelf();
            b65Var.a.invalidate();
            b65Var.h = true;
        }
        c65Var.w |= i;
    }

    public final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u55.b():void");
    }
}
