package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o5c {
    public TLRPC.TL_forumTopic a;
    public gy9 b;
    public final s5c c;

    public o5c(s5c s5cVar) {
        this.c = s5cVar;
    }

    public final long a() {
        gy9 gy9Var = this.b;
        if (gy9Var != null) {
            return gy9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = s5c.r0;
        if (this.c.c) {
            return bh3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
