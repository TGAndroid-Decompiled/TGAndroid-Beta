package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u9c implements a49 {
    public final TLRPC.TL_forumTopic a;
    public final v9c b;

    public u9c(v9c v9cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = v9cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void f() {
        y9c y9cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        y9cVar.a0(tL_forumTopic.id);
        bm.g3(new zrb(this, tL_forumTopic, (byte) 14), 300L);
    }

    @Override
    public final void b(zx7 zx7Var) {
    }
}
