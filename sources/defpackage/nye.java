package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nye {
    public TLRPC.TL_forumTopic a;
    public m3a b;
    public final rye c;

    public nye(rye ryeVar) {
        this.c = ryeVar;
    }

    public final long a() {
        m3a m3aVar = this.b;
        if (m3aVar != null) {
            return m3aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = rye.u0;
        if (this.c.c) {
            return gj3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
