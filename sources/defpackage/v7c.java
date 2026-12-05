package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v7c {
    public TLRPC.TL_forumTopic a;
    public d0a b;
    public final z7c c;

    public v7c(z7c z7cVar) {
        this.c = z7cVar;
    }

    public final long a() {
        d0a d0aVar = this.b;
        if (d0aVar != null) {
            return d0aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = z7c.r0;
        if (this.c.c) {
            return uh3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
