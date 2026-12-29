package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class u74 {
    public final s74 a = new s74();
    public final s74 b = new s74();
    public final t74 c = new s74();
    public final t74 d = new s74();
    public final t74 e = new s74();

    public final void a(nxc nxcVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        k2c k2cVar = nxcVar.message;
        if (k2cVar.anchor_msg_id != 0) {
            this.e.a.add(k2cVar);
        } else if (k2cVar.welcome) {
            TLRPC.TL_message b = v74.b(k2cVar);
            dc7 dc7Var = new dc7(i, (TLRPC.Message) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true);
            b.edit_date = ConnectionsManager.getInstance(i).getCurrentTime();
            b.flags |= 32768;
            this.b.a(k2cVar, b, dc7Var);
        } else {
            this.d.a.add(k2cVar);
        }
    }

    public final void b(yyc yycVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        k2c k2cVar = yycVar.message;
        if (k2cVar.anchor_msg_id != 0) {
            this.e.a.add(k2cVar);
        } else if (k2cVar.welcome) {
            TLRPC.TL_message b = v74.b(k2cVar);
            this.a.a(k2cVar, b, new dc7(i, (TLRPC.Message) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true));
        } else {
            this.c.a.add(k2cVar);
        }
    }
}
