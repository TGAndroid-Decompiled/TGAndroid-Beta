package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hdc {
    public TLRPC.TL_forumTopic a;
    public g4a b;
    public final ldc c;

    public hdc(ldc ldcVar) {
        this.c = ldcVar;
    }

    public final long a() {
        g4a g4aVar = this.b;
        if (g4aVar != null) {
            return g4aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = ldc.r0;
        if (this.c.c) {
            return qi3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
