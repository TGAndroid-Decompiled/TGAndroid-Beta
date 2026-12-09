package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v8c {
    public TLRPC.TL_forumTopic a;
    public j1a b;
    public final z8c c;

    public v8c(z8c z8cVar) {
        this.c = z8cVar;
    }

    public final long a() {
        j1a j1aVar = this.b;
        if (j1aVar != null) {
            return j1aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = z8c.r0;
        if (this.c.c) {
            return gi3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
