package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t5c implements j09 {
    public final TLRPC.TL_forumTopic a;
    public final u5c b;

    public t5c(u5c u5cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = u5cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void f() {
        x5c x5cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        x5cVar.Z(tL_forumTopic.id);
        pl.f3(new ieb(this, tL_forumTopic, (byte) 23), 300L);
    }

    @Override
    public final void e(tu7 tu7Var) {
    }
}
