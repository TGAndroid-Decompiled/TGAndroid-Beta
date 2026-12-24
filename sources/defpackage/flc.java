package defpackage;

import org.telegram.tgnet.TLRPC;
public final class flc {
    public TLRPC.TL_forumTopic a;
    public pba b;
    public final jlc c;

    public flc(jlc jlcVar) {
        this.c = jlcVar;
    }

    public final long a() {
        pba pbaVar = this.b;
        if (pbaVar != null) {
            return pbaVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = jlc.u0;
        if (this.c.c) {
            return km3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
