package defpackage;

import org.telegram.tgnet.TLRPC;
public final class oic implements ya9 {
    public final TLRPC.TL_forumTopic a;
    public final pic b;

    public oic(pic picVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = picVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void h() {
        sic sicVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        sicVar.g0(tL_forumTopic.id);
        cm.g3(new nic(this, tL_forumTopic, (byte) 0), 300L);
    }

    @Override
    public final void g(g48 g48Var) {
    }
}
