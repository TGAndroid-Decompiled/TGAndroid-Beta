package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public final class j74 extends i74 {
    public final void b(int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            TLRPC.TL_message b = l74.b((TL_ephemeral.EphemeralMessage) obj);
            int i4 = i;
            ConcurrentHashMap concurrentHashMap3 = concurrentHashMap;
            ConcurrentHashMap concurrentHashMap4 = concurrentHashMap2;
            fc7 fc7Var = new fc7(i4, (TLRPC.Message) b, (AbstractMap) concurrentHashMap3, (AbstractMap) concurrentHashMap4, true, true);
            long E0 = fc7.E0(b);
            if (i2 != 0) {
                b.edit_date = i2;
                b.flags |= 32768;
            }
            kp6 kp6Var = this.b;
            TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) kp6Var.f(E0);
            if (tL_messages_messages == null) {
                tL_messages_messages = new TLRPC.TL_messages_messages();
                kp6Var.k(E0, tL_messages_messages);
            }
            tL_messages_messages.messages.add(b);
            kp6 kp6Var2 = this.c;
            ArrayList arrayList2 = (ArrayList) kp6Var2.f(E0);
            if (arrayList2 == null) {
                arrayList2 = ho4.s(kp6Var2, E0);
            }
            arrayList2.add(fc7Var);
            i = i4;
            concurrentHashMap = concurrentHashMap3;
            concurrentHashMap2 = concurrentHashMap4;
        }
    }
}
