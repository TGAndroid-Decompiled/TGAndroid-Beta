package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g6c {
    public TLRPC.TL_forumTopic a;
    public vy9 b;
    public final k6c c;

    public g6c(k6c k6cVar) {
        this.c = k6cVar;
    }

    public final long a() {
        vy9 vy9Var = this.b;
        if (vy9Var != null) {
            return vy9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = k6c.r0;
        if (this.c.c) {
            return uh3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
