package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h6c {
    public TLRPC.TL_forumTopic a;
    public wy9 b;
    public final l6c c;

    public h6c(l6c l6cVar) {
        this.c = l6cVar;
    }

    public final long a() {
        wy9 wy9Var = this.b;
        if (wy9Var != null) {
            return wy9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = l6c.r0;
        if (this.c.c) {
            return vh3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
