package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oac {
    public TLRPC.TL_forumTopic a;
    public j2a b;
    public final sac c;

    public oac(sac sacVar) {
        this.c = sacVar;
    }

    public final long a() {
        j2a j2aVar = this.b;
        if (j2aVar != null) {
            return j2aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = sac.r0;
        if (this.c.c) {
            return si3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
