package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jve {
    public TLRPC.TL_forumTopic a;
    public r1a b;
    public final nve c;

    public jve(nve nveVar) {
        this.c = nveVar;
    }

    public final long a() {
        r1a r1aVar = this.b;
        if (r1aVar != null) {
            return r1aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = nve.u0;
        if (this.c.c) {
            return fj3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
