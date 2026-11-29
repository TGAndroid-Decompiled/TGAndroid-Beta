package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k3c {
    public TLRPC.TL_forumTopic a;
    public fw9 b;
    public final o3c c;

    public k3c(o3c o3cVar) {
        this.c = o3cVar;
    }

    public final long a() {
        fw9 fw9Var = this.b;
        if (fw9Var != null) {
            return fw9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = o3c.r0;
        if (this.c.c) {
            return fh3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
