package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m5c {
    public TLRPC.TL_forumTopic a;
    public fy9 b;
    public final q5c c;

    public m5c(q5c q5cVar) {
        this.c = q5cVar;
    }

    public final long a() {
        fy9 fy9Var = this.b;
        if (fy9Var != null) {
            return fy9Var.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = q5c.r0;
        if (this.c.c) {
            return bh3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
