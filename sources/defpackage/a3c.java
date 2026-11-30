package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a3c {
    public TLRPC.TL_forumTopic a;
    public vv9 b;
    public final e3c c;

    public a3c(e3c e3cVar) {
        this.c = e3cVar;
    }

    public final long a() {
        vv9 vv9Var = this.b;
        if (vv9Var != null) {
            return vv9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = e3c.r0;
        if (this.c.c) {
            return fg3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
