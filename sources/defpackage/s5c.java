package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s5c implements h09 {
    public final TLRPC.TL_forumTopic a;
    public final t5c b;

    public s5c(t5c t5cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = t5cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void f() {
        w5c w5cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        w5cVar.Z(tL_forumTopic.id);
        ol.e3(new heb(this, tL_forumTopic, (byte) 23), 300L);
    }

    @Override
    public final void e(su7 su7Var) {
    }
}
