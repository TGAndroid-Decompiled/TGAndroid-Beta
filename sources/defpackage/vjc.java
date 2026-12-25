package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vjc {
    public TLRPC.TL_forumTopic a;
    public paa b;
    public final zjc c;

    public vjc(zjc zjcVar) {
        this.c = zjcVar;
    }

    public final long a() {
        paa paaVar = this.b;
        if (paaVar != null) {
            return paaVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = zjc.u0;
        if (this.c.c) {
            return im3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
