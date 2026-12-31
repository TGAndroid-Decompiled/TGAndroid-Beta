package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
public final class t54 extends oh2 {
    public final void P(int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, int i2) {
        bm6 bm6Var = (bm6) this.d;
        bm6 bm6Var2 = (bm6) this.c;
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            thc b = u54.b((fxb) obj);
            z77 z77Var = new z77(i, (fac) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true);
            long E0 = z77.E0(b);
            if (i2 != 0) {
                b.edit_date = i2;
                b.flags |= 32768;
            }
            rnd rndVar = (rnd) bm6Var2.f(E0);
            if (rndVar == null) {
                rndVar = new rnd();
                bm6Var2.k(E0, rndVar);
            }
            rndVar.messages.add(b);
            ArrayList arrayList2 = (ArrayList) bm6Var.f(E0);
            if (arrayList2 == null) {
                arrayList2 = zo6.s(bm6Var, E0);
            }
            arrayList2.add(z77Var);
        }
    }
}
