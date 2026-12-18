package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bjc {
    public TLRPC.TL_forumTopic a;
    public baa b;
    public final fjc c;

    public bjc(fjc fjcVar) {
        this.c = fjcVar;
    }

    public final long a() {
        baa baaVar = this.b;
        if (baaVar != null) {
            return baaVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = fjc.u0;
        if (this.c.c) {
            return gl3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
