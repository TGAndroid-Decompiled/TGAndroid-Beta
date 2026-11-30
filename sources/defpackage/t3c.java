package defpackage;

import org.telegram.tgnet.TLRPC;
public final class t3c implements ny8 {
    public final TLRPC.TL_forumTopic a;
    public final u3c b;

    public t3c(u3c u3cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = u3cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void j() {
        x3c x3cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        x3cVar.Y(tL_forumTopic.id);
        hl.e3(new pcb(this, tL_forumTopic, (byte) 22), 300L);
    }

    @Override
    public final void e(ys7 ys7Var) {
    }
}
