package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b8c implements y29 {
    public final TLRPC.TL_forumTopic a;
    public final c8c b;

    public b8c(c8c c8cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = c8cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void e() {
        f8c f8cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        f8cVar.a0(tL_forumTopic.id);
        am.g3(new nqb(this, tL_forumTopic, (byte) 14), 300L);
    }

    @Override
    public final void b(cx7 cx7Var) {
    }
}
