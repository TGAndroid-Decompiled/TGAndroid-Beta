package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public final class m74 extends l74 {
    public final void b(int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            TLRPC.TL_message b = o74.b((TL_ephemeral.EphemeralMessage) obj);
            int i4 = i;
            ConcurrentHashMap concurrentHashMap3 = concurrentHashMap;
            ConcurrentHashMap concurrentHashMap4 = concurrentHashMap2;
            db7 db7Var = new db7(i4, (TLRPC.Message) b, (AbstractMap) concurrentHashMap3, (AbstractMap) concurrentHashMap4, true, true);
            long B0 = db7.B0(b);
            if (i2 != 0) {
                b.edit_date = i2;
                b.flags |= 32768;
            }
            wo6 wo6Var = this.b;
            TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) wo6Var.f(B0);
            if (tL_messages_messages == null) {
                tL_messages_messages = new TLRPC.TL_messages_messages();
                wo6Var.k(B0, tL_messages_messages);
            }
            tL_messages_messages.messages.add(b);
            wo6 wo6Var2 = this.c;
            ArrayList arrayList2 = (ArrayList) wo6Var2.f(B0);
            if (arrayList2 == null) {
                arrayList2 = jo4.s(wo6Var2, B0);
            }
            arrayList2.add(db7Var);
            i = i4;
            concurrentHashMap = concurrentHashMap3;
            concurrentHashMap2 = concurrentHashMap4;
        }
    }
}
