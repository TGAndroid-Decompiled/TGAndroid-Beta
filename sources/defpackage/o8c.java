package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o8c {
    public TLRPC.TL_forumTopic a;
    public a1a b;
    public final s8c c;

    public o8c(s8c s8cVar) {
        this.c = s8cVar;
    }

    public final long a() {
        a1a a1aVar = this.b;
        if (a1aVar != null) {
            return a1aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = s8c.r0;
        if (this.c.c) {
            return fi3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
