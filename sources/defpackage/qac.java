package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qac {
    public TLRPC.TL_forumTopic a;
    public k2a b;
    public final uac c;

    public qac(uac uacVar) {
        this.c = uacVar;
    }

    public final long a() {
        k2a k2aVar = this.b;
        if (k2aVar != null) {
            return k2aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = uac.r0;
        if (this.c.c) {
            return si3.n(tL_forumTopic.from_id);
        }
        return tL_forumTopic.id;
    }
}
