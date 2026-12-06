package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n7c implements z19 {
    public final TLRPC.TL_forumTopic a;
    public final o7c b;

    public n7c(o7c o7cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = o7cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void h() {
        r7c r7cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        r7cVar.Z(tL_forumTopic.id);
        ul.f3(new x0c(this, tL_forumTopic, (byte) 4), 300L);
    }

    @Override
    public final void g(kw7 kw7Var) {
    }
}
