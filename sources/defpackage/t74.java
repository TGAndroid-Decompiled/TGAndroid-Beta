package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class t74 extends s74 {
    public final void b(int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            TLRPC.TL_message b = v74.b((k2c) obj);
            int i4 = i;
            ConcurrentHashMap concurrentHashMap3 = concurrentHashMap;
            ConcurrentHashMap concurrentHashMap4 = concurrentHashMap2;
            dc7 dc7Var = new dc7(i4, (TLRPC.Message) b, (AbstractMap) concurrentHashMap3, (AbstractMap) concurrentHashMap4, true, true);
            long E0 = dc7.E0(b);
            if (i2 != 0) {
                b.edit_date = i2;
                b.flags |= 32768;
            }
            sp6 sp6Var = this.b;
            kfd kfdVar = (kfd) sp6Var.f(E0);
            if (kfdVar == null) {
                kfdVar = new kfd();
                sp6Var.k(E0, kfdVar);
            }
            kfdVar.messages.add(b);
            sp6 sp6Var2 = this.c;
            ArrayList arrayList2 = (ArrayList) sp6Var2.f(E0);
            if (arrayList2 == null) {
                arrayList2 = zt6.s(sp6Var2, E0);
            }
            arrayList2.add(dc7Var);
            i = i4;
            concurrentHashMap = concurrentHashMap3;
            concurrentHashMap2 = concurrentHashMap4;
        }
    }
}
