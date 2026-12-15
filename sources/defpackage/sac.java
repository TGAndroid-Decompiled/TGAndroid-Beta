package defpackage;

import org.telegram.tgnet.TLRPC;
public final class sac {
    public TLRPC.TL_forumTopic a;
    public m2a b;
    public final wac c;

    public sac(wac wacVar) {
        this.c = wacVar;
    }

    public final long a() {
        m2a m2aVar = this.b;
        if (m2aVar != null) {
            return m2aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = wac.r0;
        if (this.c.c) {
            return si3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
