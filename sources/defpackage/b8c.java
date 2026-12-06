package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b8c {
    public TLRPC.TL_forumTopic a;
    public o0a b;
    public final f8c c;

    public b8c(f8c f8cVar) {
        this.c = f8cVar;
    }

    public final long a() {
        o0a o0aVar = this.b;
        if (o0aVar != null) {
            return o0aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = f8c.r0;
        if (this.c.c) {
            return ai3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
