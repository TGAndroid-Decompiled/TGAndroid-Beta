package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h4c {
    public TLRPC.TL_forumTopic a;
    public dx9 b;
    public final l4c c;

    public h4c(l4c l4cVar) {
        this.c = l4cVar;
    }

    public final long a() {
        dx9 dx9Var = this.b;
        if (dx9Var != null) {
            return dx9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = l4c.r0;
        if (this.c.c) {
            return ig3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
