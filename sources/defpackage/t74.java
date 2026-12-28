package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class t74 {
    public final r74 a = new r74();
    public final r74 b = new r74();
    public final s74 c = new r74();
    public final s74 d = new r74();
    public final s74 e = new r74();

    public final void a(vuc vucVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        tzb tzbVar = vucVar.message;
        if (tzbVar.anchor_msg_id != 0) {
            this.e.a.add(tzbVar);
        } else if (tzbVar.welcome) {
            TLRPC.TL_message b = u74.b(tzbVar);
            xa7 xa7Var = new xa7(i, (TLRPC.Message) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true);
            b.edit_date = ConnectionsManager.getInstance(i).getCurrentTime();
            b.flags |= 32768;
            this.b.a(tzbVar, b, xa7Var);
        } else {
            this.d.a.add(tzbVar);
        }
    }

    public final void b(fwc fwcVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        tzb tzbVar = fwcVar.message;
        if (tzbVar.anchor_msg_id != 0) {
            this.e.a.add(tzbVar);
        } else if (tzbVar.welcome) {
            TLRPC.TL_message b = u74.b(tzbVar);
            this.a.a(tzbVar, b, new xa7(i, (TLRPC.Message) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true));
        } else {
            this.c.a.add(tzbVar);
        }
    }
}
