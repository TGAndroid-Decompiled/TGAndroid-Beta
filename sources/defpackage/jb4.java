package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
public final class jb4 {
    public final hb4 a = new hb4();
    public final hb4 b = new hb4();
    public final ib4 c = new hb4();
    public final ib4 d = new hb4();
    public final ib4 e = new hb4();

    public final void a(tbc tbcVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        TL_ephemeral.EphemeralMessage ephemeralMessage = tbcVar.message;
        if (ephemeralMessage.anchor_msg_id != 0) {
            this.e.a.add(ephemeralMessage);
        } else if (ephemeralMessage.welcome) {
            TLRPC.TL_message b = kb4.b(ephemeralMessage);
            vh7 vh7Var = new vh7(i, (TLRPC.Message) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true);
            b.edit_date = ConnectionsManager.getInstance(i).getCurrentTime();
            b.flags |= 32768;
            this.b.a(ephemeralMessage, b, vh7Var);
        } else {
            this.d.a.add(ephemeralMessage);
        }
    }

    public final void b(ddc ddcVar, int i, ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        TL_ephemeral.EphemeralMessage ephemeralMessage = ddcVar.message;
        if (ephemeralMessage.anchor_msg_id != 0) {
            this.e.a.add(ephemeralMessage);
        } else if (ephemeralMessage.welcome) {
            TLRPC.TL_message b = kb4.b(ephemeralMessage);
            this.a.a(ephemeralMessage, b, new vh7(i, (TLRPC.Message) b, (AbstractMap) concurrentHashMap, (AbstractMap) concurrentHashMap2, true, true));
        } else {
            this.c.a.add(ephemeralMessage);
        }
    }
}
