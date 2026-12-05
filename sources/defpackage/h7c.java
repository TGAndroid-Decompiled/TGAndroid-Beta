package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h7c implements q19 {
    public final TLRPC.TL_forumTopic a;
    public final i7c b;

    public h7c(i7c i7cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = i7cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void d() {
        l7c l7cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        l7cVar.Z(tL_forumTopic.id);
        pl.f3(new q0c(this, tL_forumTopic, (byte) 4), 300L);
    }

    @Override
    public final void b(dw7 dw7Var) {
    }
}
