package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hac {
    public TLRPC.TL_forumTopic a;
    public g2a b;
    public final lac c;

    public hac(lac lacVar) {
        this.c = lacVar;
    }

    public final long a() {
        g2a g2aVar = this.b;
        if (g2aVar != null) {
            return g2aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = lac.r0;
        if (this.c.c) {
            return ri3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
