package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j5c {
    public TLRPC.TL_forumTopic a;
    public cy9 b;
    public final n5c c;

    public j5c(n5c n5cVar) {
        this.c = n5cVar;
    }

    public final long a() {
        cy9 cy9Var = this.b;
        if (cy9Var != null) {
            return cy9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = n5c.r0;
        if (this.c.c) {
            return bh3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
