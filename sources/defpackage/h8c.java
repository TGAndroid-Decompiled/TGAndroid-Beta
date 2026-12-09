package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h8c implements j39 {
    public final TLRPC.TL_forumTopic a;
    public final i8c b;

    public h8c(i8c i8cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = i8cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void k() {
        l8c l8cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        l8cVar.Z(tL_forumTopic.id);
        bm.g3(new rqb(this, tL_forumTopic, (byte) 14), 300L);
    }

    @Override
    public final void f(px7 px7Var) {
    }
}
