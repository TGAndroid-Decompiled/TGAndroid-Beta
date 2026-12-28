package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class s74 extends r74 {
    public final void b(int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            TLRPC.TL_message b = u74.b((tzb) obj);
            int i4 = i;
            ConcurrentHashMap concurrentHashMap3 = concurrentHashMap;
            ConcurrentHashMap concurrentHashMap4 = concurrentHashMap2;
            xa7 xa7Var = new xa7(i4, (TLRPC.Message) b, (AbstractMap) concurrentHashMap3, (AbstractMap) concurrentHashMap4, true, true);
            long E0 = xa7.E0(b);
            if (i2 != 0) {
                b.edit_date = i2;
                b.flags |= 32768;
            }
            xo6 xo6Var = this.b;
            rcd rcdVar = (rcd) xo6Var.f(E0);
            if (rcdVar == null) {
                rcdVar = new rcd();
                xo6Var.k(E0, rcdVar);
            }
            rcdVar.messages.add(b);
            xo6 xo6Var2 = this.c;
            ArrayList arrayList2 = (ArrayList) xo6Var2.f(E0);
            if (arrayList2 == null) {
                arrayList2 = ss6.s(xo6Var2, E0);
            }
            arrayList2.add(xa7Var);
            i = i4;
            concurrentHashMap = concurrentHashMap3;
            concurrentHashMap2 = concurrentHashMap4;
        }
    }
}
