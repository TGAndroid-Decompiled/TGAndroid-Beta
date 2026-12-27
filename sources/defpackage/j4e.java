package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j4e {
    public TLRPC.TL_forumTopic a;
    public hba b;
    public final n4e c;

    public j4e(n4e n4eVar) {
        this.c = n4eVar;
    }

    public final long a() {
        hba hbaVar = this.b;
        if (hbaVar != null) {
            return hbaVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = n4e.u0;
        if (this.c.c) {
            return dm3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
